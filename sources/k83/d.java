package k83;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes13.dex */
public final class d extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f287331d;

    /* renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f287332e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f287333f;

    /* renamed from: g, reason: collision with root package name */
    public HashSet f287334g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f287335h;

    /* renamed from: i, reason: collision with root package name */
    public HashSet f287336i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f287337m;

    /* renamed from: n, reason: collision with root package name */
    public final int f287338n;

    /* renamed from: o, reason: collision with root package name */
    public int f287339o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.plugin.multitalk.model.j f287340p;

    public d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f287331d = context;
        this.f287332e = new CopyOnWriteArrayList();
        this.f287338n = 1;
        this.f287339o = 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f287332e;
        int size = copyOnWriteArrayList.size();
        int i16 = this.f287338n;
        if (size > 12) {
            this.f287337m = true;
            this.f287339o = 1;
            return copyOnWriteArrayList.size() + i16 + this.f287339o;
        }
        this.f287337m = false;
        this.f287339o = 0;
        return copyOnWriteArrayList.size() + i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 == 0) {
            return 2;
        }
        return (i16 == getItemCount() - 1 && this.f287337m) ? 3 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02f0  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r28, int r29) {
        /*
            Method dump skipped, instructions count: 1459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.d.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f287331d).inflate(R.layout.bvq, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new j(viewInflate);
    }

    public final int v() {
        Context context = this.f287331d;
        int iK = is4.a.k(context) - is4.a.b(context, com.tencent.mm.plugin.appbrand.jsapi.pay.e2.CTRL_INDEX);
        int i16 = oj.h(context).x;
        int i17 = this.f287338n;
        return iK > i16 ? (getItemCount() - i17) - this.f287339o < 5 ? i16 / 2 : i16 / 3 : (getItemCount() - i17) - this.f287339o < 5 ? iK / 2 : iK / 3;
    }
}
