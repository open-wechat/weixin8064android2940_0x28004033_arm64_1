package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class m0 extends yp4.b {

    /* renamed from: m, reason: collision with root package name */
    public View f194649m;

    /* renamed from: n, reason: collision with root package name */
    public View f194650n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f194651o;

    /* renamed from: p, reason: collision with root package name */
    public WeImageView f194652p;

    @Override // yp4.b
    public void a() {
    }

    @Override // yp4.b
    public int c() {
        return R.layout.c8u;
    }

    @Override // yp4.b
    public int d() {
        return 2;
    }

    @Override // yp4.b
    public void i(View view) {
        this.f194650n = view.findViewById(R.id.aey);
        this.f194649m = view.findViewById(R.id.f40071af3);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.f40068af0);
        this.f194652p = weImageView;
        weImageView.setIconColor(((Context) this.f438412g.get()).getResources().getColor(R.color.BW_50));
        this.f194651o = (TextView) view.findViewById(R.id.f40073af5);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    @Override // yp4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j() {
        /*
            Method dump skipped, instructions count: 1103
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.banner.m0.j():boolean");
    }

    @Override // yp4.b
    public void l(int i16) {
        if (!this.f438414i) {
            if (i16 == 0) {
                m2.e("MicroMsg.OtherOnlineBanner", "isViewInitialized() should not be false!", null);
                return;
            }
            return;
        }
        View view = this.f194650n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/banner/OtherOnlineBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/conversation/banner/OtherOnlineBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final boolean m(Object obj, int i16) {
        return obj == null || ((Integer) obj).intValue() != i16;
    }
}
