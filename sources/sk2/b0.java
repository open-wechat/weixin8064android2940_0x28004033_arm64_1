package sk2;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fk2.o3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import wq4.nn2;
import xm2.p9;

/* loaded from: classes2.dex */
public final class b0 extends j implements p9 {

    /* renamed from: r, reason: collision with root package name */
    public final String f356939r;

    /* renamed from: s, reason: collision with root package name */
    public ProgressBar f356940s;

    /* renamed from: t, reason: collision with root package name */
    public WeImageView f356941t;

    /* renamed from: u, reason: collision with root package name */
    public WeImageView f356942u;

    /* renamed from: v, reason: collision with root package name */
    public BaseFinderFeed f356943v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f356944w;

    /* renamed from: x, reason: collision with root package name */
    public Runnable f356945x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f356939r = "Finder.ShareGuideNextUIC";
    }

    public static final void P3(b0 b0Var, int i16) {
        RecyclerView recyclerView = b0Var.f356981g;
        if (recyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderShareGuideNextUIC", "scrollToNext", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/share/FinderShareGuideNextUIC", "scrollToNext", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
        m2.j(b0Var.f356939r, "[doPullDown]", null);
        b0Var.Q3(0L);
        o3.b(o3.f230525a, b0Var.getActivity(), i16, null, 4, null);
        b0Var.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clear() {
        h3 h3VarO0;
        View view;
        RecyclerView recyclerView = this.f356981g;
        if (recyclerView == null || (h3VarO0 = recyclerView.o0(0)) == null || (view = h3VarO0.itemView) == null) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id.e_k);
        FinderVideoLayout finderVideoLayout = viewFindViewById instanceof FinderVideoLayout ? (FinderVideoLayout) viewFindViewById : null;
        if (finderVideoLayout != null) {
            finderVideoLayout.V(this);
        }
    }

    @Override // sk2.j
    public int E3() {
        return R.id.aue;
    }

    @Override // sk2.j
    public void F3(List feeds) {
        kotlin.jvm.internal.o.g(feeds, "feeds");
        this.f356986o = feeds;
        if (feeds.size() > 1) {
            Object obj = feeds.get(1);
            this.f356943v = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        }
    }

    @Override // sk2.j
    public void G3(RecyclerView recyclerView) {
        RoundCornerRelativeLayout roundCornerRelativeLayout;
        h3 h3VarO0;
        View view;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.G3(recyclerView);
        RecyclerView recyclerView2 = this.f356981g;
        if (recyclerView2 != null && (h3VarO0 = recyclerView2.o0(0)) != null && (view = h3VarO0.itemView) != null) {
            View viewFindViewById = view.findViewById(R.id.e_k);
            FinderVideoLayout finderVideoLayout = viewFindViewById instanceof FinderVideoLayout ? (FinderVideoLayout) viewFindViewById : null;
            if (finderVideoLayout != null) {
                finderVideoLayout.s(this);
            }
            this.f356941t = (WeImageView) view.findViewById(R.id.g99);
            this.f356942u = (WeImageView) view.findViewById(R.id.dq6);
            int[] iArr = new int[2];
            WeImageView weImageView = this.f356941t;
            if (weImageView != null) {
                weImageView.getLocationInWindow(iArr);
            }
            int i16 = iArr[0];
            int i17 = iArr[1];
            WeImageView weImageView2 = this.f356942u;
            if (weImageView2 != null) {
                weImageView2.setVisibility(4);
            }
            WeImageView weImageView3 = this.f356942u;
            Object layoutParams = weImageView3 != null ? weImageView3.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = i16;
                layoutParams2.topMargin = i17;
                WeImageView weImageView4 = this.f356942u;
                if (weImageView4 != null) {
                    weImageView4.setLayoutParams(layoutParams2);
                }
            }
            FinderFullSeekBarLayout finderFullSeekBarLayout = this.f356984m;
            if (finderFullSeekBarLayout != null) {
                finderFullSeekBarLayout.setFakeFloatPlayIcon(this.f356942u);
            }
        }
        View view2 = this.f356979e;
        if (view2 == null || (roundCornerRelativeLayout = (RoundCornerRelativeLayout) view2.findViewById(R.id.gvv)) == null) {
            return;
        }
        roundCornerRelativeLayout.setOnClickListener(y.f357020d);
    }

    @Override // sk2.j
    public void J3() {
        super.J3();
        BaseFinderFeed baseFinderFeed = this.f356943v;
        if (!(baseFinderFeed != null && 2 == baseFinderFeed.h()) && this.f356944w) {
            WeImageView weImageView = this.f356941t;
            if (!(weImageView != null && weImageView.getVisibility() == 0)) {
                WeImageView weImageView2 = this.f356941t;
                if (weImageView2 != null) {
                    weImageView2.setVisibility(0);
                }
                WeImageView weImageView3 = this.f356941t;
                if (weImageView3 != null) {
                    weImageView3.setAlpha(1.0f);
                }
            }
        }
        WeImageView weImageView4 = this.f356942u;
        if (weImageView4 != null) {
            weImageView4.setVisibility(8);
        }
        m2.j(this.f356939r, "[hide]", null);
    }

    @Override // sk2.j
    public void K3(float f16) {
        super.K3(f16);
        Q3(0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    @Override // sk2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M3() {
        /*
            r5 = this;
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r0 = com.tencent.mm.plugin.finder.storage.a20.E2
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L91
            androidx.appcompat.app.AppCompatActivity r0 = r5.getActivity()
            java.lang.String r3 = "context"
            kotlin.jvm.internal.o.g(r0, r3)
            boolean r3 = r0 instanceof com.tencent.mm.ui.MMFragmentActivity
            r4 = 0
            if (r3 == 0) goto L37
            d05.z r3 = d05.z.f207384a
            d05.v r0 = r3.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r3 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r0 = r0.a(r3)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r0 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r0
            goto L38
        L37:
            r0 = r4
        L38:
            if (r0 == 0) goto L44
            wq4.al2 r0 = r0.J3()
            r3 = 5
            int r0 = r0.getInteger(r3)
            goto L45
        L44:
            r0 = r1
        L45:
            r3 = 25
            if (r0 == r3) goto L50
            r3 = 38
            if (r0 != r3) goto L4e
            goto L50
        L4e:
            r0 = r1
            goto L51
        L50:
            r0 = r2
        L51:
            if (r0 == 0) goto L91
            java.util.List r0 = r5.f356986o
            if (r0 == 0) goto L87
            int r3 = r0.size()
            if (r3 <= r2) goto L87
            java.lang.Object r0 = r0.get(r1)
            boolean r3 = r0 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            if (r3 == 0) goto L68
            r4 = r0
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r4 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r4
        L68:
            if (r4 == 0) goto L7b
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r4.getFeedObject()
            if (r0 == 0) goto L7b
            com.tencent.mm.protocal.protobuf.FinderObject r0 = r0.getFeedObject()
            if (r0 == 0) goto L7b
            int r0 = r0.getPermissionFlag()
            goto L7c
        L7b:
            r0 = r1
        L7c:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L82
            r0 = r2
            goto L83
        L82:
            r0 = r1
        L83:
            if (r0 != 0) goto L87
            r0 = r2
            goto L88
        L87:
            r0 = r1
        L88:
            if (r0 == 0) goto L91
            boolean r0 = j42.e.a()
            if (r0 == 0) goto L91
            r1 = r2
        L91:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sk2.b0.M3():boolean");
    }

    @Override // sk2.j
    public void N3() {
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        String string;
        boolean z16 = this.f356980f;
        String str = this.f356939r;
        if (z16 || I3()) {
            m2.j(str, "[show] return due to isShowing:" + this.f356980f + " or isNotAllow:false", null);
            return;
        }
        View view = this.f356979e;
        ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.gvx) : null;
        BaseFinderFeed baseFinderFeed = this.f356943v;
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null && (objectDesc = feedObject2.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && media.size() > 0) {
            String coverUrl = media.get(0).getCoverUrl();
            if (coverUrl == null || coverUrl.length() == 0) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(media.get(0).getThumbUrl());
                String thumb_url_token = media.get(0).getThumb_url_token();
                if (thumb_url_token == null) {
                    thumb_url_token = "";
                }
                sb6.append(thumb_url_token);
                string = sb6.toString();
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(media.get(0).getCoverUrl());
                String cover_url_token = media.get(0).getCover_url_token();
                if (cover_url_token == null) {
                    cover_url_token = "";
                }
                sb7.append(cover_url_token);
                string = sb7.toString();
            }
            if (imageView != null) {
                p1 p1Var = p1.f319052a;
                p1Var.e().b(new z3(string, f40.f119622f), p1Var.h(o1.f319043y)).c(imageView);
            }
        }
        if (imageView != null) {
            imageView.setOnClickListener(new x(this));
        }
        BaseFinderFeed baseFinderFeed2 = this.f356943v;
        if (baseFinderFeed2 != null) {
            Activity context = getContext();
            View view2 = this.f356979e;
            TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.gvw) : null;
            if (textView != null) {
                FinderObjectDesc objectDesc2 = baseFinderFeed2.getFeedObject().getFeedObject().getObjectDesc();
                LinkedList<nn2> short_title = objectDesc2 != null ? objectDesc2.getShort_title() : null;
                SpannableString flowCardDescSpan = baseFinderFeed2.getFeedObject().getFlowCardDescSpan();
                if (flowCardDescSpan == null || flowCardDescSpan.length() == 0) {
                    if (short_title != null && (short_title.isEmpty() ^ true)) {
                        textView.setVisibility(0);
                        textView.setText(((w90.e) ((x90.x) n0.c(x90.x.class))).Ba(context, ((nn2) ph5.n0.V(short_title)).getString(0)));
                    } else if (x8.K0(baseFinderFeed2.getFeedObject().getDescription())) {
                        textView.setVisibility(8);
                        textView.setText("");
                    } else {
                        textView.setVisibility(0);
                        textView.setText(baseFinderFeed2.getFeedObject().getDescriptionSpan());
                    }
                } else {
                    textView.setVisibility(0);
                    textView.setText(baseFinderFeed2.getFeedObject().getFlowCardDescSpan());
                }
                sj.a(textView);
                textView.setOnClickListener(new a0(this));
            }
        }
        View view3 = this.f356979e;
        View viewFindViewById = view3 != null ? view3.findViewById(R.id.gvu) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new w(this));
        }
        View view4 = this.f356979e;
        ImageView imageView2 = view4 != null ? (ImageView) view4.findViewById(R.id.age) : null;
        View view5 = this.f356979e;
        ImageView imageView3 = view5 != null ? (ImageView) view5.findViewById(R.id.agq) : null;
        o65.d dVar = new o65.d();
        int iB = qg.a(getContext()).f196354a - is4.a.b(getContext(), 32);
        int iB2 = is4.a.b(getContext(), 122);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iB2));
        arrayList.add(Integer.valueOf(iB));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderShareGuideNextUIC", "initBlur", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/share/FinderShareGuideNextUIC", "initBlur", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(Color.parseColor("#61F0F0F0"));
        dVar.b(bitmapCreateBitmap);
        dVar.f316905b = iB;
        dVar.f316906c = iB2;
        ra5.b bVarB = dVar.f316908e.f316957b.b();
        bVarB.d(20.0f);
        bVarB.e(5.0f);
        dVar.a(new v(imageView2));
        if (imageView3 != null) {
            imageView3.setImageDrawable(new ColorDrawable(getResources().getColor(R.color.f35340k)));
        }
        if (this.f356979e != null) {
            L3(is4.a.b(getContext(), 176), 300L);
        }
        o3.b(o3.f230525a, getActivity(), 3, null, 4, null);
        View view6 = this.f356979e;
        ProgressBar progressBar = view6 != null ? (ProgressBar) view6.findViewById(R.id.gvy) : null;
        this.f356940s = progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        this.f356980f = true;
        m2.j(str, "[show]", null);
    }

    public final void Q3(long j16) {
        View view = this.f356979e;
        if (view != null) {
            view.removeCallbacks(this.f356945x);
        }
        z zVar = new z(this);
        this.f356945x = zVar;
        View view2 = this.f356979e;
        if (view2 != null) {
            view2.postDelayed(zVar, j16);
        }
    }

    @Override // sk2.j
    public String getTag() {
        return this.f356939r;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        View view = this.f356979e;
        if (view != null) {
            view.removeCallbacks(this.f356945x);
        }
        clear();
    }

    @Override // xm2.p9
    public void onVideoPause() {
        this.f356944w = true;
        ProgressBar progressBar = this.f356940s;
        if (progressBar == null || progressBar.getVisibility() != 0) {
            return;
        }
        progressBar.setVisibility(8);
        View view = this.f356979e;
        if (view != null) {
            view.removeCallbacks(this.f356945x);
        }
    }

    @Override // xm2.p9
    public void onVideoPlay() {
        this.f356944w = false;
    }

    @Override // xm2.p9
    public void x2(long j16, long j17) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f356939r = "Finder.ShareGuideNextUIC";
    }
}
