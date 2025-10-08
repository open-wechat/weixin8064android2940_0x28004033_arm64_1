package uw0;

import com.tencent.mm.msgsubscription.ui.SubscribeMsgRequestProxyUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestProxyUI f376292d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI) {
        super(0);
        this.f376292d = subscribeMsgRequestProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList<String> stringArrayListExtra = this.f376292d.getIntent().getStringArrayListExtra("key_template_id_list");
        kotlin.jvm.internal.o.d(stringArrayListExtra);
        return stringArrayListExtra;
    }
}
