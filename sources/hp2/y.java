package hp2;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.LocalVideoCropInfoParcelable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.PhotoView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.h24;
import wq4.q04;

/* loaded from: classes2.dex */
public class y extends e {

    /* renamed from: p, reason: collision with root package name */
    public View f264283p;

    /* renamed from: q, reason: collision with root package name */
    public PhotoView f264284q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f264285r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f264286s;

    /* renamed from: t, reason: collision with root package name */
    public View f264287t;

    /* renamed from: u, reason: collision with root package name */
    public View f264288u;

    /* renamed from: v, reason: collision with root package name */
    public ArrayList f264289v;

    /* renamed from: w, reason: collision with root package name */
    public ArrayList f264290w;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f264291x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f264292y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f264291x = new ArrayList();
        this.f264292y = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
    @Override // hp2.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public hp2.q0 a() {
        /*
            r25 = this;
            r0 = r25
            java.util.ArrayList r1 = r0.f264289v
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L11
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = r3
            goto L12
        L11:
            r1 = r2
        L12:
            r4 = 0
            java.lang.String r5 = "Finder.PostMixMediaWidget"
            if (r1 != 0) goto L51
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "media list "
            r1.<init>(r6)
            java.util.ArrayList r6 = r0.f264289v
            kotlin.jvm.internal.o.d(r6)
            int r6 = r6.size()
            r1.append(r6)
            java.lang.String r6 = ", thumb list "
            r1.append(r6)
            java.util.ArrayList r6 = r0.f264291x
            int r7 = r6.size()
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r4)
            java.util.ArrayList r1 = r0.f264289v
            kotlin.jvm.internal.o.d(r1)
            int r1 = r1.size()
            int r5 = r6.size()
            if (r1 != r5) goto L4f
            goto L57
        L4f:
            r2 = r3
            goto L57
        L51:
            java.lang.String r1 = "media list null"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r4)
            goto L4f
        L57:
            if (r2 == 0) goto L9a
            wq4.o04 r8 = new wq4.o04
            r8.<init>()
            java.util.ArrayList r1 = r0.f264289v
            kotlin.jvm.internal.o.d(r1)
            java.util.Iterator r1 = r1.iterator()
            r2 = r3
        L68:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L89
            java.lang.Object r5 = r1.next()
            int r6 = r2 + 1
            if (r2 < 0) goto L85
            java.lang.String r5 = (java.lang.String) r5
            java.util.LinkedList r7 = r8.getList(r3)
            wq4.q04 r2 = r0.m(r2, r5)
            r7.add(r2)
            r2 = r6
            goto L68
        L85:
            ph5.c0.p()
            throw r4
        L89:
            hp2.q0 r1 = new hp2.q0
            r6 = 1
            r7 = 8
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 120(0x78, float:1.68E-43)
            r14 = 0
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r1
        L9a:
            hp2.q0 r1 = new hp2.q0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 120(0x78, float:1.68E-43)
            r24 = 0
            r15 = r1
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: hp2.y.a():hp2.q0");
    }

    @Override // hp2.n
    public View b() {
        Context context = this.f264162d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        View viewInflate = ((Activity) context).getLayoutInflater().inflate(R.layout.b5t, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f264283p = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.o78);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f264284q = (PhotoView) viewFindViewById;
        View view = this.f264283p;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.f42254je3);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f264285r = (TextView) viewFindViewById2;
        View view2 = this.f264283p;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.ozq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f264286s = (ImageView) viewFindViewById3;
        View view3 = this.f264283p;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(R.id.jur);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f264287t = viewFindViewById4;
        View view4 = this.f264283p;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById5 = view4.findViewById(R.id.lzf);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f264288u = viewFindViewById5;
        View view5 = this.f264283p;
        if (view5 != null) {
            return view5;
        }
        kotlin.jvm.internal.o.o("rootView");
        throw null;
    }

    @Override // hp2.e
    public boolean c() {
        ArrayList<String> arrayList = this.f264289v;
        if (arrayList == null) {
            return true;
        }
        for (String str : arrayList) {
            if (TextUtils.isEmpty(str) || !w6.k(str)) {
                m2.j("Finder.PostVideoWidget", "[PostMixMediaWidget] widget file:" + str + " lost!", null);
                return false;
            }
        }
        return true;
    }

    @Override // hp2.e
    public oh5.l g() {
        View view = this.f264283p;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(view.getWidth());
        View view2 = this.f264283p;
        if (view2 != null) {
            return new oh5.l(numValueOf, Integer.valueOf(view2.getHeight()));
        }
        kotlin.jvm.internal.o.o("rootView");
        throw null;
    }

    @Override // hp2.e
    public void k() {
        m2.j("PostMediaWidget", "refresh thumbLocalUrl", null);
        Bundle bundle = this.f264163e;
        this.f264289v = bundle != null ? bundle.getStringArrayList("MEDIA_FILE_LIST") : null;
        Bundle bundle2 = this.f264163e;
        this.f264290w = bundle2 != null ? bundle2.getIntegerArrayList("MEDIA_TYPE_LIST") : null;
        Bundle bundle3 = this.f264163e;
        ArrayList<String> stringArrayList = bundle3 != null ? bundle3.getStringArrayList("MEDIA_THUMB_LIST") : null;
        Bundle bundle4 = this.f264163e;
        kotlin.jvm.internal.o.d(bundle4);
        ArrayList<Parcelable> parcelableArrayList = bundle4.getParcelableArrayList("VIDEO_CROP_LIST");
        if (parcelableArrayList != null) {
            for (Parcelable parcelable : parcelableArrayList) {
                ArrayList arrayList = this.f264292y;
                if (parcelable == null || !(parcelable instanceof LocalVideoCropInfoParcelable)) {
                    arrayList.add(null);
                } else {
                    arrayList.add(((LocalVideoCropInfoParcelable) parcelable).f122985d);
                }
            }
        }
        ArrayList arrayList2 = this.f264289v;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = this.f264289v;
        kotlin.jvm.internal.o.d(arrayList3);
        if (arrayList3.size() > 1) {
            TextView textView = this.f264285r;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mediaCountView");
                throw null;
            }
            textView.setVisibility(8);
            TextView textView2 = this.f264285r;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("mediaCountView");
                throw null;
            }
            ArrayList arrayList4 = this.f264289v;
            kotlin.jvm.internal.o.d(arrayList4);
            textView2.setText(this.f264162d.getString(R.string.d0v, Integer.valueOf(arrayList4.size())));
            View view = this.f264287t;
            if (view == null) {
                kotlin.jvm.internal.o.o("multiIcon");
                throw null;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view, arrayList5.toArray(), "com/tencent/mm/plugin/finder/widget/post/PostMixMediaWidget", "refresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/widget/post/PostMixMediaWidget", "refresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            TextView textView3 = this.f264285r;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("mediaCountView");
                throw null;
            }
            textView3.setVisibility(8);
        }
        ot4.d.b(new u(this, stringArrayList), "Finder_Post_Create_Media_Thumb");
    }

    public final q04 m(int i16, String file) {
        kotlin.jvm.internal.o.g(file, "file");
        ArrayList arrayList = this.f264290w;
        Integer num = arrayList != null ? (Integer) arrayList.get(i16) : null;
        ArrayList arrayList2 = this.f264291x;
        if (num != null && 2 == num.intValue()) {
            im2.e0 e0Var = im2.e0.f270956a;
            Object obj = arrayList2.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            return e0Var.e(file, (String) obj);
        }
        im2.e0 e0Var2 = im2.e0.f270956a;
        String str = (String) arrayList2.get(i16);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        ArrayList arrayList3 = this.f264292y;
        return e0Var2.f(file, str, (56 & 4) != 0 ? null : arrayList3.size() > i16 ? (h24) arrayList3.get(i16) : null, (56 & 8) != 0 ? "" : null, (56 & 16) != 0 ? "" : null, (56 & 32) != 0 ? null : null);
    }

    public final PhotoView n() {
        PhotoView photoView = this.f264284q;
        if (photoView != null) {
            return photoView;
        }
        kotlin.jvm.internal.o.o("thumbIv");
        throw null;
    }

    @Override // hp2.n
    public void onDestroy() {
    }
}
