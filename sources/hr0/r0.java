package hr0;

import android.widget.RadioGroup;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class r0 implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f264492a;

    public r0(s0 s0Var) {
        this.f264492a = s0Var;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i16) {
        kotlin.jvm.internal.o.g(radioGroup, "radioGroup");
        radioGroup.performHapticFeedback(6);
        this.f264492a.c(i16 == R.id.rpa ? m0.f264469d : i16 == R.id.s46 ? m0.f264470e : i16 == R.id.s8e ? m0.f264471f : m0.f264469d);
    }
}
