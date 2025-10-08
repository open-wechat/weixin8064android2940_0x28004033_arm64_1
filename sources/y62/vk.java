package y62;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class vk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wk f431991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f431992e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f431993f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk(wk wkVar, View view, View view2) {
        super(0);
        this.f431991d = wkVar;
        this.f431992e = view;
        this.f431993f = view2;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        wk wkVar = this.f431991d;
        String str = wkVar.f432076m;
        StringBuilder sb6 = new StringBuilder("showVoteDescPage on beforePageAnimEnd!winnerContainner:");
        j72.q qVar = wkVar.f432078o;
        sb6.append((qVar == null || (viewGroup2 = qVar.f278309h) == null) ? null : Integer.valueOf(viewGroup2.getVisibility()));
        sb6.append(",participantContainner:");
        j72.a aVar = wkVar.f432079p;
        sb6.append((aVar == null || (viewGroup = aVar.f278091g) == null) ? null : Integer.valueOf(viewGroup.getVisibility()));
        sb6.append(",voteDescContainer:");
        j72.f fVar = wkVar.f432080q;
        sb6.append((fVar == null || (view = fVar.f278169h) == null) ? null : Integer.valueOf(view.getVisibility()));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        j72.q qVar2 = wkVar.f432078o;
        if (qVar2 != null) {
            qVar2.f(8);
        }
        j72.a aVar2 = wkVar.f432079p;
        if (aVar2 != null) {
            aVar2.c(8);
        }
        this.f431992e.setTranslationX(0.0f);
        this.f431993f.setTranslationX(0.0f);
        return oh5.f0.f319900a;
    }
}
