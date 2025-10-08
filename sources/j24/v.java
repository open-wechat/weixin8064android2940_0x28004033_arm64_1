package j24;

import android.widget.CompoundButton;

/* loaded from: classes3.dex */
public final /* synthetic */ class v implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f276431a;

    public v(di5.p function) {
        kotlin.jvm.internal.o.g(function, "function");
        this.f276431a = function;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final /* synthetic */ void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        this.f276431a.invoke(compoundButton, Boolean.valueOf(z16));
    }
}
