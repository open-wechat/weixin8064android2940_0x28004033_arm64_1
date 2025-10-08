package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import rg0.j1;

/* loaded from: classes10.dex */
public class e extends yp4.b {

    /* renamed from: m, reason: collision with root package name */
    public f f194598m;

    /* renamed from: n, reason: collision with root package name */
    public h f194599n;

    /* renamed from: o, reason: collision with root package name */
    public View f194600o;

    /* renamed from: p, reason: collision with root package name */
    public d f194601p;

    public e(Context context) {
        super(context);
        this.f194600o = null;
    }

    @Override // yp4.b
    public void a() {
        if (j1.b().m()) {
            n8.b().q().e(this.f194598m);
        }
    }

    @Override // yp4.b
    public int c() {
        return R.layout.f44088dh;
    }

    @Override // yp4.b
    public void i(View view) {
        View viewFindViewById = view.findViewById(R.id.f39506nf);
        this.f194600o = viewFindViewById;
        h hVar = new h();
        this.f194599n = hVar;
        hVar.f194609a = viewFindViewById;
        hVar.f194610b = (Button) view.findViewById(R.id.f39366jo);
        this.f194599n.f194610b.setOnClickListener(new a(this));
        this.f194600o.setOnClickListener(new b(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d3  */
    @Override // yp4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j() {
        /*
            Method dump skipped, instructions count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.banner.e.j():boolean");
    }

    @Override // yp4.b
    public void k() {
        this.f194598m = null;
    }

    @Override // yp4.b
    public void l(int i16) {
        View view = this.f194600o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/banner/ADBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/conversation/banner/ADBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
