package fh2;

import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f229324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f229325e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16, d dVar) {
        super(0);
        this.f229324d = i16;
        this.f229325e = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        ea.i iVarK;
        StringBuilder sb6 = new StringBuilder("onStreamTabChange position: ");
        int i16 = this.f229324d;
        sb6.append(i16);
        sb6.append(" tabLayout: ");
        d dVar = this.f229325e;
        sb6.append(dVar.f229330d);
        sb6.append(' ');
        m2.j("Finder.LiveTabListConvert", sb6.toString(), null);
        TabLayout tabLayout = dVar.f229330d;
        if (tabLayout != null && (iVarK = tabLayout.k(i16)) != null && !iVarK.a()) {
            iVarK.b();
        }
        return f0.f319900a;
    }
}
