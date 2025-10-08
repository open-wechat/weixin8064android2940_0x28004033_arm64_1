package od2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class u1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f318600d;

    /* renamed from: e, reason: collision with root package name */
    public final String f318601e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f318602f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f318603g;

    /* renamed from: h, reason: collision with root package name */
    public int f318604h;

    /* renamed from: i, reason: collision with root package name */
    public di5.p f318605i;

    public u1(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f318600d = context;
        this.f318601e = "FinderLive.AnchorStickerTextSelectorAdapter";
        this.f318602f = oh5.h.a(t1.f318569d);
        this.f318603g = oh5.h.a(r1.f318513d);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return v().size();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r8, int r9) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.u1.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f318600d).inflate(R.layout.dei, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new q1(viewInflate);
    }

    public final LinkedList v() {
        return (LinkedList) ((oh5.n) this.f318603g).getValue();
    }
}
