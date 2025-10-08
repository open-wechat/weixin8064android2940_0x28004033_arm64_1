package t42;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f360953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f360954e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f360955f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f360956g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3, View view) {
        super(0);
        this.f360953d = viewGroup;
        this.f360954e = viewGroup2;
        this.f360955f = viewGroup3;
        this.f360956g = view;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f360953d;
        viewGroup.setVisibility(0);
        viewGroup.setAlpha(1.0f);
        this.f360954e.setVisibility(8);
        this.f360955f.animate().setDuration(250L).alpha(1.0f);
        View view = this.f360956g;
        if (view.getVisibility() == 0) {
            view.animate().setDuration(250L).alpha(1.0f);
        }
        return oh5.f0.f319900a;
    }
}
