package cz4;

import android.text.SpannableString;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class v0 extends a2 implements xy4.p {

    /* renamed from: r */
    public q00.e f207252r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // xy4.p
    public void B2(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemFinderFeedUIC", "[onItemClick] position:%s", Integer.valueOf(i16));
    }

    @Override // cz4.a2
    public SpannableString B3() {
        return new SpannableString("");
    }

    @Override // cz4.a2
    public xy4.n C3() {
        return null;
    }

    @Override // xy4.p
    public void K0(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemFinderFeedUIC", "[onItemLongClick] position:%s", Integer.valueOf(i16));
    }
}
