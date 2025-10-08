package com.tencent.mars.comm;

import android.net.Network;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import java.net.InetAddress;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MultiNetLinkWaysUtil$resolveHostByCellularImpl$1$1 extends q implements a {
    final /* synthetic */ Object $dnsTimer;
    final /* synthetic */ String $host;
    final /* synthetic */ h0 $ip;
    final /* synthetic */ MultiNetLinkWaysUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiNetLinkWaysUtil$resolveHostByCellularImpl$1$1(MultiNetLinkWaysUtil multiNetLinkWaysUtil, String str, h0 h0Var, Object obj) {
        super(0);
        this.this$0 = multiNetLinkWaysUtil;
        this.$host = str;
        this.$ip = h0Var;
        this.$dnsTimer = obj;
    }

    @Override // di5.a
    public /* bridge */ /* synthetic */ Object invoke() throws UnknownHostException {
        m44invoke();
        return f0.f319900a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m44invoke() throws UnknownHostException {
        try {
            Network network = this.this$0.mMobileNetwork;
            o.d(network);
            InetAddress byName = network.getByName(this.$host);
            if (byName != null && byName.getHostAddress() != null) {
                h0 h0Var = this.$ip;
                String hostAddress = byName.getHostAddress();
                o.d(hostAddress);
                h0Var.f292782d = hostAddress;
            }
        } catch (Exception e16) {
            m2.e("MultiNetLinkWaysUtil", "mMobileNetwork!!.getByName error msg:" + e16.getMessage(), null);
        }
        Object obj = this.$dnsTimer;
        synchronized (obj) {
            obj.notifyAll();
        }
    }
}
