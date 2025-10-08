package uz4;

import android.widget.TextView;

/* loaded from: classes9.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f377186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f377187e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f377188f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, String str, i iVar) {
        super(1);
        this.f377186d = fVar;
        this.f377187e = str;
        this.f377188f = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar != null && (i16 = fVar.f66520a) == 0 && i16 == 0) {
            int i17 = f.f377205i;
            this.f377186d.getClass();
            f0.f377207g.putBoolean(this.f377187e + "_game_team", false);
            TextView textView = this.f377188f.f377233k;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
