package q22;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import di5.l;
import k32.q0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import pp2.f5;
import rg0.j1;
import yt4.g0;

/* loaded from: classes2.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f332542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f332543e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f332544f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f332545g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f332546h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g0 g0Var, f0 f0Var, l lVar, int i16, String str) {
        super(1);
        this.f332542d = g0Var;
        this.f332543e = f0Var;
        this.f332544f = lVar;
        this.f332545g = i16;
        this.f332546h = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        m2.j("Finder.FinderPoiHelper", "[checkMaterialPoiSwitch] business:" + this.f332542d + ", onClick clickType:" + iIntValue, null);
        this.f332543e.f292775d = iIntValue;
        l lVar = this.f332544f;
        if (iIntValue == 2) {
            lVar.invoke(Boolean.FALSE);
            j1.u().d().x(y2.USERINFO_FINDER_POST_MATERIAL_POI_SWITCH_DIALOG_CLOSE_TIME_INT_SYNC, Integer.valueOf(this.f332545g + 1));
        } else if (iIntValue == 3) {
            j1.u().d().x(y2.USERINFO_FINDER_POST_MATERIAL_POI_SWITCH_DIALOG_CLOSE_TIME_INT_SYNC, Integer.MAX_VALUE);
            lVar.invoke(Boolean.FALSE);
        } else if (iIntValue == 4) {
            lVar.invoke(Boolean.TRUE);
            String username = this.f332546h;
            o.g(username, "username");
            m2.j("Finder.FinderPoiHelper", "modMaterialPoiSwitchCallback, isEnable:true", null);
            ((f5) n0.c(f5.class)).getClass();
            q0.f286042e.t(true, new c(true, username), username);
        }
        return oh5.f0.f319900a;
    }
}
