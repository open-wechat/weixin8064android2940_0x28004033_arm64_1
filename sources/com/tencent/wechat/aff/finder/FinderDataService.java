package com.tencent.wechat.aff.finder;

import com.tencent.wechat.zidl2.ClientInvoker;
import com.tencent.wechat.zidl2.InvokerCodecDecoder;
import com.tencent.wechat.zidl2.InvokerCodecEncoder;
import gf5.qn;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class FinderDataService extends ClientInvoker {
    private static FinderDataService instance = new FinderDataService();
    private ConcurrentHashMap<Integer, reportMsgReadCGICallback> reportMsgReadCGICallbackMap = new ConcurrentHashMap<>();

    public interface reportMsgReadCGICallback {
        void complete(boolean z16);
    }

    public FinderDataService() {
        createClientInvoker("finder.FinderDataService@Get", null);
        this.methodInvokeDispatcher.put("OnreportMsgReadCGIComplete", new ClientInvoker.InvokerInterface() { // from class: ef5.b$$a
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f221175a.__OnreportMsgReadCGIComplete(invokerCodecDecoder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OnreportMsgReadCGIComplete(InvokerCodecDecoder invokerCodecDecoder) {
        int uInt32 = invokerCodecDecoder.readUInt32();
        reportMsgReadCGICallback reportmsgreadcgicallback = this.reportMsgReadCGICallbackMap.get(Integer.valueOf(uInt32));
        if (reportmsgreadcgicallback != null) {
            reportmsgreadcgicallback.complete(invokerCodecDecoder.readBoolean());
            this.reportMsgReadCGICallbackMap.remove(Integer.valueOf(uInt32));
        }
    }

    public static FinderDataService getInstance() {
        return instance;
    }

    public void configService(String str, String str2, String str3) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("configService");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeString(str2);
            invokerCodecEncoder.writeString(str3);
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("FinderDataService.configService failed", e16);
        }
    }

    public void reportMsgReadCGIAsync(String str, String str2, qn qnVar, reportMsgReadCGICallback reportmsgreadcgicallback) {
        try {
            int iGenTaskId = (int) this.taskIdConvertor.GenTaskId();
            if (reportmsgreadcgicallback != null) {
                this.reportMsgReadCGICallbackMap.put(Integer.valueOf(iGenTaskId), reportmsgreadcgicallback);
            }
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("reportMsgReadCGI");
            invokerCodecEncoder.writeUInt32(iGenTaskId);
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeString(str2);
            invokerCodecEncoder.writeInt32(qnVar.f243737d);
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("FinderDataService.reportMsgReadCGI failed", e16);
        }
    }

    public void testHello() {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("testHello");
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("FinderDataService.testHello failed", e16);
        }
    }
}
