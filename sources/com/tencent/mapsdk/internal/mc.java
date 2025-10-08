package com.tencent.mapsdk.internal;

import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.NetResponse;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class mc extends lu {

    /* renamed from: a, reason: collision with root package name */
    private NetResponse f31849a;

    private static InputStream a(InputStream inputStream) {
        return inputStream;
    }

    @Override // com.tencent.mapsdk.internal.lu
    public final void b() throws IOException {
        super.b();
        NetResponse netResponse = this.f31849a;
        if (netResponse != null) {
            kt.a((Closeable) netResponse.getInputStream());
        }
    }

    @Override // com.tencent.mapsdk.internal.lu
    public InputStream e(String str) {
        NetRequest.NetRequestBuilder netRequestBuilderUrl = NetManager.getInstance().builder().url(str);
        a(netRequestBuilderUrl);
        NetResponse netResponseDoStream = netRequestBuilderUrl.doStream();
        this.f31849a = netResponseDoStream;
        if (netResponseDoStream == null) {
            a(new NetResponse(netRequestBuilderUrl.getNetRequest()));
            return null;
        }
        InputStream inputStream = netResponseDoStream.getInputStream();
        a(this.f31849a);
        return inputStream;
    }

    public void a(NetRequest.NetRequestBuilder netRequestBuilder) {
    }

    public void a(NetResponse netResponse) {
    }
}
