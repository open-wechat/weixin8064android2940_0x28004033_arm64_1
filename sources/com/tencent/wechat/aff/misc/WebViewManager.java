package com.tencent.wechat.aff.misc;

import com.tencent.wechat.aff.misc.WebViewProto;
import com.tencent.wechat.zidl2.ClientInvoker;
import com.tencent.wechat.zidl2.InvokerCodecDecoder;
import com.tencent.wechat.zidl2.InvokerCodecEncoder;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class WebViewManager extends ClientInvoker {
    private static WebViewManager instance = new WebViewManager();
    private ConcurrentHashMap<Long, ReadDynamicMenuConfigCallback> readDynamicMenuConfigCallbackMap = new ConcurrentHashMap<>();

    /* loaded from: classes6.dex */
    public interface ReadDynamicMenuConfigCallback {
        void complete(WebViewProto.ReadDynamicMenuConfigResp readDynamicMenuConfigResp);
    }

    public WebViewManager() {
        createClientInvoker("misc.WebViewManager@Get");
        this.methodInvokeDispatcher.put("OnReadDynamicMenuConfigComplete", new ClientInvoker.InvokerInterface() { // from class: com.tencent.wechat.aff.misc.WebViewManager$$a
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f202953a.__OnReadDynamicMenuConfigComplete(invokerCodecDecoder);
            }
        });
    }

    public void __OnReadDynamicMenuConfigComplete(InvokerCodecDecoder invokerCodecDecoder) {
        long jLongValue = ((Long) invokerCodecDecoder.readValue(Long.TYPE)).longValue();
        ReadDynamicMenuConfigCallback readDynamicMenuConfigCallback = this.readDynamicMenuConfigCallbackMap.get(Long.valueOf(jLongValue));
        if (readDynamicMenuConfigCallback != null) {
            readDynamicMenuConfigCallback.complete((WebViewProto.ReadDynamicMenuConfigResp) ZidlUtil.pbUnSerialize(WebViewProto.ReadDynamicMenuConfigResp.getDefaultInstance(), invokerCodecDecoder.readBytes()));
            this.readDynamicMenuConfigCallbackMap.remove(Long.valueOf(jLongValue));
        }
    }

    public static WebViewManager getInstance() {
        return instance;
    }

    @Override // com.tencent.wechat.zidl2.ClientInvoker
    public Object createInnerManager(String str) {
        return null;
    }

    public void readDynamicMenuConfigAsync(WebViewProto.ReadDynamicMenuConfigReq readDynamicMenuConfigReq, ReadDynamicMenuConfigCallback readDynamicMenuConfigCallback) {
        try {
            long jGenTaskId = this.taskIdConvertor.GenTaskId();
            if (readDynamicMenuConfigCallback != null) {
                this.readDynamicMenuConfigCallbackMap.put(Long.valueOf(jGenTaskId), readDynamicMenuConfigCallback);
            }
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString("direct.client.java");
            invokerCodecEncoder.writeString("ReadDynamicMenuConfig");
            invokerCodecEncoder.writeValue(Long.valueOf(jGenTaskId));
            invokerCodecEncoder.writeBytes(ZidlUtil.pbSerialize(readDynamicMenuConfigReq));
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception unused) {
            throw new RuntimeException("WebViewManager.readDynamicMenuConfig failed");
        }
    }
}
