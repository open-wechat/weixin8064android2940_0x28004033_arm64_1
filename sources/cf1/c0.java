package cf1;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.jx;
import gf5.kb0;
import gf5.nb0;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ List f23309d;

    /* renamed from: e */
    public final /* synthetic */ kb0 f23310e;

    /* renamed from: f */
    public final /* synthetic */ jx f23311f;

    /* renamed from: g */
    public final /* synthetic */ nb0 f23312g;

    /* renamed from: h */
    public final /* synthetic */ x74.e f23313h;

    /* renamed from: i */
    public final /* synthetic */ e0 f23314i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(List list, kb0 kb0Var, jx jxVar, nb0 nb0Var, x74.e eVar, e0 e0Var) {
        super(0);
        this.f23309d = list;
        this.f23310e = kb0Var;
        this.f23311f = jxVar;
        this.f23312g = nb0Var;
        this.f23313h = eVar;
        this.f23314i = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        if1.h hVar = if1.h.f269747a;
        m2.j("MicroMsg.BizAudioController", "initBizAudioPlayTaskController", null);
        hVar.c();
        List listC = this.f23309d;
        if (listC == null) {
            kb0 kb0Var = this.f23310e;
            listC = kb0Var != null ? ph5.b0.c(kb0Var) : new LinkedList();
        }
        jx jxVar = this.f23311f;
        nb0 nb0Var = this.f23312g;
        x74.e eVar = this.f23313h;
        e0.aa(this.f23314i, hVar.a(listC, jxVar, nb0Var, eVar), eVar.f421296b);
        return oh5.f0.f319900a;
    }
}
