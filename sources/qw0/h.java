package qw0;

import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import uw0.j;

/* loaded from: classes13.dex */
public final class h extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ i f340558d;

    /* renamed from: e */
    public final /* synthetic */ b f340559e;

    /* renamed from: f */
    public final /* synthetic */ String f340560f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, b bVar, String str) {
        super(1);
        this.f340558d = iVar;
        this.f340559e = bVar;
        this.f340560f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SubscribeMsgSettingData subscribeMsgSettingData = (SubscribeMsgSettingData) obj;
        i iVar = this.f340558d;
        iVar.f340563d = subscribeMsgSettingData;
        b bVar = this.f340559e;
        if (subscribeMsgSettingData == null) {
            ((j) bVar).getClass();
            m2.e("MicroMsg.BizSubscribeMsgManagerUI", "getSubscribeMsgList ERROR", null);
        } else {
            ((j) bVar).a(subscribeMsgSettingData);
        }
        iVar.i(subscribeMsgSettingData, this.f340560f);
        iVar.j(0);
        return f0.f319900a;
    }
}
