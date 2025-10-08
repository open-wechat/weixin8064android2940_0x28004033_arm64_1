package rq0;

import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class na extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f348196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(gb gbVar) {
        super(0);
        this.f348196d = gbVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new ForegroundColorSpan(js4.m.a(this.f348196d.getContext()).getColor(R.color.ac_, null));
    }
}
