package vi2;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class g1 extends UIComponent implements b32.k1 {

    /* renamed from: d */
    public View f382251d;

    /* renamed from: e */
    public wm2.n f382252e;

    /* renamed from: f */
    public wm2.a f382253f;

    /* renamed from: g */
    public di5.a f382254g;

    /* renamed from: h */
    public di5.a f382255h;

    /* renamed from: i */
    public di5.a f382256i;

    /* renamed from: m */
    public String f382257m;

    /* renamed from: n */
    public boolean f382258n;

    /* renamed from: o */
    public String f382259o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f382257m = "";
        this.f382257m = np2.c.e(getActivity());
    }

    public final void B3() {
        View view = this.f382251d;
        View viewFindViewById = view != null ? view.findViewById(R.id.m6a) : null;
        if (!(im2.m.f271005a.c(this.f382257m) || I3().N3().p())) {
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGoodsVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGoodsVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGoodsVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGoodsVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        vm2.m.f384655s.a(getActivity(), false, false);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a1(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v40, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v47, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v51, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v56, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v62, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v69, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r3v159, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r7v29, types: [java.util.ArrayList, java.util.List] */
    public final void C3() {
        ?? r132;
        String str;
        String str2;
        WeImageView weImageView;
        B3();
        View view = this.f382251d;
        View viewFindViewById = view != null ? view.findViewById(R.id.qdi) : null;
        View view2 = this.f382251d;
        View viewFindViewById2 = view2 != null ? view2.findViewById(R.id.kav) : null;
        im2.m mVar = im2.m.f271005a;
        boolean zB = mVar.b(this.f382257m);
        fk2.x1 x1Var = fk2.x1.f230685a;
        if (zB) {
            if (viewFindViewById != null) {
                fk2.x1.l(x1Var, viewFindViewById, "post_link_music", 0, 0, null, null, 60, null);
            }
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMusicVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMusicVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new c1(this));
            }
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                View view3 = viewFindViewById2;
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMusicVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMusicVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            if (viewFindViewById != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMusicVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMusicVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById2 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                View view4 = viewFindViewById2;
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMusicVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMusicVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View view5 = this.f382251d;
        View viewFindViewById3 = view5 != null ? view5.findViewById(R.id.qdh) : null;
        View view6 = this.f382251d;
        View viewFindViewById4 = view6 != null ? view6.findViewById(R.id.kau) : null;
        if (mVar.a(this.f382257m)) {
            if (viewFindViewById3 != null) {
                r132 = 0;
                fk2.x1.l(x1Var, viewFindViewById3, "post_link_audio", 0, 0, null, null, 60, null);
            } else {
                r132 = 0;
            }
            if (viewFindViewById3 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(Integer.valueOf(r132 == true ? 1 : 0));
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkAudioVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList5.get(r132 == true ? 1 : 0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkAudioVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setOnClickListener(new v0(this));
            }
            if (viewFindViewById4 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(Integer.valueOf(r132 == true ? 1 : 0));
                Collections.reverse(arrayList6);
                View view7 = viewFindViewById4;
                ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkAudioVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList6.get(r132 == true ? 1 : 0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkAudioVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            r132 = 0;
            if (viewFindViewById3 != null) {
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal7 = je0.c.f279565a;
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(viewFindViewById3, arrayList7.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkAudioVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkAudioVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById4 != null) {
                ArrayList arrayList8 = new ArrayList();
                ThreadLocal threadLocal8 = je0.c.f279565a;
                arrayList8.add(8);
                Collections.reverse(arrayList8);
                View view8 = viewFindViewById4;
                ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkAudioVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkAudioVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View view9 = this.f382251d;
        View viewFindViewById5 = view9 != null ? view9.findViewById(R.id.m6_) : null;
        View view10 = this.f382251d;
        View viewFindViewById6 = view10 != null ? view10.findViewById(R.id.ecl) : null;
        if (((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ra(b32.h.f11556a.b(np2.c.e(getActivity())))) {
            if (viewFindViewById5 != null) {
                ?? arrayList9 = new ArrayList();
                ThreadLocal threadLocal9 = je0.c.f279565a;
                arrayList9.add(Integer.valueOf((int) r132));
                Collections.reverse(arrayList9);
                ie0.a.d(viewFindViewById5, arrayList9.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkEmojiVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList9.get(r132)).intValue());
                ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkEmojiVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setOnClickListener(new y0(this));
            }
            if (viewFindViewById6 != null) {
                ?? arrayList10 = new ArrayList();
                ThreadLocal threadLocal10 = je0.c.f279565a;
                arrayList10.add(Integer.valueOf((int) r132));
                Collections.reverse(arrayList10);
                View view11 = viewFindViewById6;
                ie0.a.d(view11, arrayList10.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkEmojiVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById6.setVisibility(((Integer) arrayList10.get(r132)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkEmojiVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            if (viewFindViewById5 != null) {
                ?? arrayList11 = new ArrayList();
                ThreadLocal threadLocal11 = je0.c.f279565a;
                arrayList11.add(8);
                Collections.reverse(arrayList11);
                ie0.a.d(viewFindViewById5, arrayList11.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkEmojiVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList11.get(r132)).intValue());
                ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkEmojiVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById6 != null) {
                ?? arrayList12 = new ArrayList();
                ThreadLocal threadLocal12 = je0.c.f279565a;
                arrayList12.add(8);
                Collections.reverse(arrayList12);
                View view12 = viewFindViewById6;
                ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkEmojiVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById6.setVisibility(((Integer) arrayList12.get(r132)).intValue());
                ie0.a.f(view12, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkEmojiVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View view13 = this.f382251d;
        View viewFindViewById7 = view13 != null ? view13.findViewById(R.id.m69) : null;
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119284x0).getValue()).p()).intValue() == 1) {
            if (viewFindViewById7 != null) {
                ?? arrayList13 = new ArrayList();
                ThreadLocal threadLocal13 = je0.c.f279565a;
                arrayList13.add(Integer.valueOf((int) r132));
                Collections.reverse(arrayList13);
                ie0.a.d(viewFindViewById7, arrayList13.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkBizVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById7.setVisibility(((Integer) arrayList13.get(r132)).intValue());
                ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkBizVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById7 != null) {
                viewFindViewById7.setOnClickListener(new w0(this));
            }
        } else if (viewFindViewById7 != null) {
            ?? arrayList14 = new ArrayList();
            ThreadLocal threadLocal14 = je0.c.f279565a;
            arrayList14.add(8);
            Collections.reverse(arrayList14);
            ie0.a.d(viewFindViewById7, arrayList14.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkBizVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById7.setVisibility(((Integer) arrayList14.get(r132)).intValue());
            ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkBizVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view14 = this.f382251d;
        View viewFindViewById8 = view14 != null ? view14.findViewById(R.id.m6b) : null;
        View view15 = this.f382251d;
        View viewFindViewById9 = view15 != null ? view15.findViewById(R.id.ecu) : null;
        if (viewFindViewById8 != null) {
            ?? arrayList15 = new ArrayList();
            ThreadLocal threadLocal15 = je0.c.f279565a;
            arrayList15.add(Integer.valueOf((int) r132));
            Collections.reverse(arrayList15);
            ie0.a.d(viewFindViewById8, arrayList15.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkRedPackVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById8.setVisibility(((Integer) arrayList15.get(r132)).intValue());
            ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkRedPackVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(new d1(this));
        }
        if (viewFindViewById9 != null) {
            ?? arrayList16 = new ArrayList();
            ThreadLocal threadLocal16 = je0.c.f279565a;
            arrayList16.add(Integer.valueOf((int) r132));
            Collections.reverse(arrayList16);
            View view16 = viewFindViewById9;
            ie0.a.d(view16, arrayList16.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkRedPackVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById9.setVisibility(((Integer) arrayList16.get(r132)).intValue());
            ie0.a.f(view16, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkRedPackVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById8 != null) {
            j42.o0.e(viewFindViewById8, "finder_cover_link", 0, 0, false, true, null, new f1(this), 46, null);
        }
        View view17 = this.f382251d;
        View viewFindViewById10 = view17 != null ? view17.findViewById(R.id.m6c) : null;
        View view18 = this.f382251d;
        View viewFindViewById11 = view18 != null ? view18.findViewById(R.id.ecv) : null;
        vm2.d0 d0Var = vm2.h0.f384652i;
        if (d0Var.a(getContext())) {
            if (d0Var.b()) {
                TextView textView = viewFindViewById10 != null ? (TextView) viewFindViewById10.findViewById(R.id.olp) : null;
                if (textView != null) {
                    textView.setText(getResources().getString(R.string.dd1));
                }
                if (viewFindViewById10 != null && (weImageView = (WeImageView) viewFindViewById10.findViewById(R.id.pnp)) != null) {
                    weImageView.setImageResource(R.raw.square_play_regular);
                }
            }
            if (viewFindViewById10 != null) {
                ?? arrayList17 = new ArrayList();
                ThreadLocal threadLocal17 = je0.c.f279565a;
                arrayList17.add(Integer.valueOf((int) r132));
                Collections.reverse(arrayList17);
                ie0.a.d(viewFindViewById10, arrayList17.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkTencentVideoVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById10.setVisibility(((Integer) arrayList17.get(r132)).intValue());
                ie0.a.f(viewFindViewById10, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkTencentVideoVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById10 != null) {
                viewFindViewById10.setOnClickListener(new e1(this));
            }
            if (viewFindViewById11 != null) {
                ?? arrayList18 = new ArrayList();
                ThreadLocal threadLocal18 = je0.c.f279565a;
                arrayList18.add(Integer.valueOf((int) r132));
                Collections.reverse(arrayList18);
                View view19 = viewFindViewById11;
                ie0.a.d(view19, arrayList18.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkTencentVideoVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById11.setVisibility(((Integer) arrayList18.get(r132)).intValue());
                ie0.a.f(view19, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkTencentVideoVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            if (viewFindViewById10 != null) {
                ?? arrayList19 = new ArrayList();
                ThreadLocal threadLocal19 = je0.c.f279565a;
                arrayList19.add(8);
                Collections.reverse(arrayList19);
                ie0.a.d(viewFindViewById10, arrayList19.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkTencentVideoVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById10.setVisibility(((Integer) arrayList19.get(r132)).intValue());
                ie0.a.f(viewFindViewById10, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkTencentVideoVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById11 != null) {
                ?? arrayList20 = new ArrayList();
                ThreadLocal threadLocal20 = je0.c.f279565a;
                arrayList20.add(8);
                Collections.reverse(arrayList20);
                View view20 = viewFindViewById11;
                ie0.a.d(view20, arrayList20.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkTencentVideoVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById11.setVisibility(((Integer) arrayList20.get(r132)).intValue());
                ie0.a.f(view20, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkTencentVideoVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View view21 = this.f382251d;
        View viewFindViewById12 = view21 != null ? view21.findViewById(R.id.q_e) : null;
        k12.b bVar = k12.b.f285577e;
        q12.b bVarT = k12.a.T(bVar, this.f382257m, r132, 2, null);
        if ((bVarT != null ? bVarT.G0() : null) != null && !I3().I) {
            if (viewFindViewById12 != null) {
                ?? arrayList21 = new ArrayList();
                ThreadLocal threadLocal21 = je0.c.f279565a;
                arrayList21.add(Integer.valueOf((int) r132));
                Collections.reverse(arrayList21);
                ie0.a.d(viewFindViewById12, arrayList21.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMemberVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById12.setVisibility(((Integer) arrayList21.get(r132)).intValue());
                ie0.a.f(viewFindViewById12, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMemberVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById12 != null) {
                viewFindViewById12.setOnClickListener(new b1(this));
            }
        } else if (viewFindViewById12 != null) {
            ?? arrayList22 = new ArrayList();
            ThreadLocal threadLocal22 = je0.c.f279565a;
            arrayList22.add(8);
            Collections.reverse(arrayList22);
            ie0.a.d(viewFindViewById12, arrayList22.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMemberVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById12.setVisibility(((Integer) arrayList22.get(r132)).intValue());
            ie0.a.f(viewFindViewById12, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkMemberVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view22 = this.f382251d;
        View viewFindViewById13 = view22 != null ? view22.findViewById(R.id.tss) : null;
        View view23 = this.f382251d;
        View viewFindViewById14 = view23 != null ? view23.findViewById(R.id.swp) : null;
        String username = this.f382257m;
        kotlin.jvm.internal.o.g(username, "username");
        q12.b bVarT2 = k12.a.T(bVar, username, r132, 2, null);
        boolean z16 = ((bVarT2 != null ? bVarT2.D0().getLong(51) : 0L) & 1) != 0 ? true : r132;
        if ((((Number) ((o32.g) ((oh5.n) a20.B3).getValue()).p()).intValue() == 1 ? true : r132) == true) {
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("LogPost.FinderPostChecker", "checkSupoportGame isShowGameLink:" + z16, null);
        }
        if (z16) {
            if (viewFindViewById13 == null) {
                str = "LogPost.FinderPostChecker";
                str2 = gl.d4.COL_USERNAME;
            } else {
                ?? arrayList23 = new ArrayList();
                ThreadLocal threadLocal23 = je0.c.f279565a;
                arrayList23.add(Integer.valueOf((int) r132));
                Collections.reverse(arrayList23);
                Object[] array = arrayList23.toArray();
                str = "LogPost.FinderPostChecker";
                str2 = gl.d4.COL_USERNAME;
                ie0.a.d(viewFindViewById13, array, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGameVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById13.setVisibility(((Integer) arrayList23.get(r132)).intValue());
                ie0.a.f(viewFindViewById13, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGameVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById13 != null) {
                viewFindViewById13.setOnClickListener(new z0(this));
            }
            if (viewFindViewById14 != null) {
                ?? arrayList24 = new ArrayList();
                ThreadLocal threadLocal24 = je0.c.f279565a;
                arrayList24.add(Integer.valueOf((int) r132));
                Collections.reverse(arrayList24);
                ie0.a.d(viewFindViewById14, arrayList24.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGameVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById14.setVisibility(((Integer) arrayList24.get(r132)).intValue());
                ie0.a.f(viewFindViewById14, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGameVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            str = "LogPost.FinderPostChecker";
            str2 = gl.d4.COL_USERNAME;
            if (viewFindViewById13 != null) {
                ?? arrayList25 = new ArrayList();
                ThreadLocal threadLocal25 = je0.c.f279565a;
                arrayList25.add(8);
                Collections.reverse(arrayList25);
                ie0.a.d(viewFindViewById13, arrayList25.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGameVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById13.setVisibility(((Integer) arrayList25.get(r132)).intValue());
                ie0.a.f(viewFindViewById13, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGameVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById14 != null) {
                ?? arrayList26 = new ArrayList();
                ThreadLocal threadLocal26 = je0.c.f279565a;
                arrayList26.add(8);
                Collections.reverse(arrayList26);
                ie0.a.d(viewFindViewById14, arrayList26.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGameVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById14.setVisibility(((Integer) arrayList26.get(r132)).intValue());
                ie0.a.f(viewFindViewById14, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkGameVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View view24 = this.f382251d;
        View viewFindViewById15 = view24 != null ? view24.findViewById(R.id.tsr) : null;
        View view25 = this.f382251d;
        View viewFindViewById16 = view25 != null ? view25.findViewById(R.id.swo) : null;
        String str3 = this.f382257m;
        kotlin.jvm.internal.o.g(str3, str2);
        q12.b bVarT3 = k12.a.T(bVar, str3, r132, 2, null);
        boolean z17 = ((bVarT3 != null ? bVarT3.D0().getLong(51) : 0L) & 2) != 0 ? true : r132;
        if ((((Number) ((o32.g) ((oh5.n) a20.C3).getValue()).p()).intValue() == 1 ? true : r132) == true) {
            z17 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkSupportDrama isShowDramaLink:" + z17, null);
        }
        if (!z17) {
            if (viewFindViewById15 != null) {
                ?? arrayList27 = new ArrayList();
                ThreadLocal threadLocal27 = je0.c.f279565a;
                arrayList27.add(8);
                Collections.reverse(arrayList27);
                View view26 = viewFindViewById15;
                ie0.a.d(view26, arrayList27.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkDramaVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById15.setVisibility(((Integer) arrayList27.get(r132)).intValue());
                ie0.a.f(view26, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkDramaVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById16 == null) {
                return;
            }
            ?? arrayList28 = new ArrayList();
            ThreadLocal threadLocal28 = je0.c.f279565a;
            arrayList28.add(8);
            Collections.reverse(arrayList28);
            ie0.a.d(viewFindViewById16, arrayList28.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkDramaVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById16.setVisibility(((Integer) arrayList28.get(r132)).intValue());
            ie0.a.f(viewFindViewById16, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkDramaVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (viewFindViewById15 != null) {
            ?? arrayList29 = new ArrayList();
            ThreadLocal threadLocal29 = je0.c.f279565a;
            arrayList29.add(Integer.valueOf((int) r132));
            Collections.reverse(arrayList29);
            View view27 = viewFindViewById15;
            ie0.a.d(view27, arrayList29.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkDramaVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById15.setVisibility(((Integer) arrayList29.get(r132)).intValue());
            ie0.a.f(view27, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkDramaVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById15 != null) {
            viewFindViewById15.setOnClickListener(new x0(this));
        }
        if (viewFindViewById16 == null) {
            return;
        }
        ?? arrayList30 = new ArrayList();
        ThreadLocal threadLocal30 = je0.c.f279565a;
        arrayList30.add(Integer.valueOf((int) r132));
        Collections.reverse(arrayList30);
        ie0.a.d(viewFindViewById16, arrayList30.toArray(), "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkDramaVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById16.setVisibility(((Integer) arrayList30.get(r132)).intValue());
        ie0.a.f(viewFindViewById16, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC", "checkDramaVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final boolean D3() {
        oh5.g gVar = c70.f119444a;
        if (((Number) ((o32.g) ((oh5.n) c70.f119452i).getValue()).p()).intValue() == 1) {
            if (!(getIntent().getLongExtra("key_topic_id", 0L) != 0)) {
                return true;
            }
        }
        return false;
    }

    public final void E3(int i16) {
        G3().B3(i16, 0).b();
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean F3() {
        /*
            r8 = this;
            oh5.g r0 = com.tencent.mm.plugin.finder.storage.c70.f119444a
            oh5.g r0 = com.tencent.mm.plugin.finder.storage.c70.f119457n
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L1c
            r0 = r1
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 == 0) goto L80
            boolean r0 = r8.f382258n
            if (r0 != 0) goto L80
            android.content.Intent r0 = r8.getIntent()
            java.lang.String r3 = "key_topic_id"
            r4 = 0
            long r6 = r0.getLongExtra(r3, r4)
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L35
            r0 = r1
            goto L36
        L35:
            r0 = r2
        L36:
            if (r0 != 0) goto L80
            wm2.n r0 = r8.f382252e
            r3 = 0
            if (r0 == 0) goto L5a
            android.content.Intent r0 = r0.f393631i
            if (r0 == 0) goto L48
            java.lang.String r4 = "saveExtendReadingLink"
            java.lang.String r0 = r0.getStringExtra(r4)
            goto L49
        L48:
            r0 = r3
        L49:
            if (r0 == 0) goto L54
            int r0 = r0.length()
            if (r0 != 0) goto L52
            goto L54
        L52:
            r0 = r2
            goto L55
        L54:
            r0 = r1
        L55:
            r0 = r0 ^ r1
            if (r0 != r1) goto L5a
            r0 = r1
            goto L5b
        L5a:
            r0 = r2
        L5b:
            if (r0 != 0) goto L6e
            vi2.h1 r0 = r8.G3()
            vm2.j0 r0 = r0.f382268f
            if (r0 == 0) goto L69
            vm2.b r0 = (vm2.b) r0
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r3 = r0.f384641f
        L69:
            if (r3 == 0) goto L6c
            goto L6e
        L6c:
            r0 = r2
            goto L6f
        L6e:
            r0 = r1
        L6f:
            if (r0 != 0) goto L80
            com.tencent.mm.plugin.finder.post.PostMainUIC r0 = r8.I3()
            hp2.o r0 = r0.N3()
            boolean r0 = r0.o()
            if (r0 != 0) goto L80
            goto L81
        L80:
            r1 = r2
        L81:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vi2.g1.F3():boolean");
    }

    public final h1 G3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(h1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (h1) c1VarA;
    }

    public final PostMainUIC I3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(PostMainUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (PostMainUIC) c1VarA;
    }

    public final void J3() {
        wm2.a aVar = this.f382253f;
        if (aVar != null) {
            aVar.b();
        }
        wm2.n nVar = this.f382252e;
        if (nVar != null) {
            nVar.c();
        }
        this.f382258n = true;
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        this.f382257m = np2.c.e(getActivity());
        C3();
    }
}
