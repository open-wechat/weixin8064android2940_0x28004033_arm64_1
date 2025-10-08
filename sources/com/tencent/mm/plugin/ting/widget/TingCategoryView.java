package com.tencent.mm.plugin.ting.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxTingSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w1;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.MMPAGView;
import f94.d;
import f94.e;
import f94.f;
import f94.h;
import f94.i;
import f94.j;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.n;
import ph5.c0;
import qa0.t;
import s74.m0;
import v55.c1;
import wq4.b96;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u001b\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015B#\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0017J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006R\u001b\u0010\f\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000f\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/ting/widget/TingCategoryView;", "Landroid/widget/RelativeLayout;", "", "color", "Loh5/f0;", "setContainerBackgroundColor", "", "getAccessibilityDesc", "d", "Loh5/g;", "getCornerRadius", "()I", "cornerRadius", "e", "getCoverSize", "coverSize", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "f94/d", "ting-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingCategoryView extends RelativeLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f164880t = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g cornerRadius;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g coverSize;

    /* renamed from: f, reason: collision with root package name */
    public View f164883f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f164884g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f164885h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f164886i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f164887m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f164888n;

    /* renamed from: o, reason: collision with root package name */
    public RelativeLayout f164889o;

    /* renamed from: p, reason: collision with root package name */
    public MMPAGView f164890p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f164891q;

    /* renamed from: r, reason: collision with root package name */
    public View f164892r;

    /* renamed from: s, reason: collision with root package name */
    public View f164893s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TingCategoryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCornerRadius() {
        return ((Number) ((n) this.cornerRadius).getValue()).intValue();
    }

    private final int getCoverSize() {
        return ((Number) ((n) this.coverSize).getValue()).intValue();
    }

    public final void b(View view) {
        ImageView imageView = this.f164884g;
        if (imageView == null) {
            o.o("mTingCategoryCover");
            throw null;
        }
        if (!(!o.b(this, view))) {
            imageView = null;
        }
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.f164885h;
        if (imageView2 == null) {
            o.o("mTingCategoryRoundCover");
            throw null;
        }
        if (!(!o.b(this, view))) {
            imageView2 = null;
        }
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.f164889o;
        if (relativeLayout == null) {
            o.o("mTingCategoryPagLayout");
            throw null;
        }
        RelativeLayout relativeLayout2 = o.b(this, view) ^ true ? relativeLayout : null;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ting/widget/TingCategoryView", "hideAllCoverExcept", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/ting/widget/TingCategoryView", "hideAllCoverExcept", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void c(ImageView imageView, b96 b96Var, w1 w1Var) {
        if (imageView == null) {
            return;
        }
        String str = b96Var.f395385m;
        boolean z16 = false;
        if (!(str == null || str.length() == 0) && w6.k(b96Var.f395385m)) {
            z16 = true;
        }
        String str2 = z16 ? b96Var.f395385m : b96Var.f395381f;
        t tVar = (t) n0.c(t.class);
        o.d(str2);
        int iBa = ((m0) ((t) n0.c(t.class))).Ba();
        m0 m0Var = (m0) tVar;
        m0Var.getClass();
        m0Var.Ca(str2, imageView, iBa, 512, 512, w1Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(com.tencent.mm.view.MMPAGView r6, java.util.List r7) {
        /*
            r5 = this;
            r0 = 0
            r6.setVisibility(r0)
            boolean r1 = r6.f()
            if (r1 == 0) goto Ld
            r6.n()
        Ld:
            boolean r1 = r6.getUseRfx()
            java.lang.String r2 = "path(...)"
            java.lang.String r3 = "pag_cover_genre_piece.pag"
            if (r1 != 0) goto L5f
            org.libpag.PAGComposition r1 = r6.getComposition()
            boolean r4 = r1 instanceof org.libpag.PAGFile
            if (r4 == 0) goto L31
            org.libpag.PAGFile r1 = (org.libpag.PAGFile) r1
            java.lang.String r4 = r1.path()
            kotlin.jvm.internal.o.f(r4, r2)
            boolean r0 = wk5.i0.l(r4, r3, r0)
            if (r0 == 0) goto L31
            goto L3d
        L31:
            android.content.Context r0 = r5.getContext()
            android.content.res.AssetManager r0 = r0.getAssets()
            org.libpag.PAGFile r1 = org.libpag.PAGFile.Load(r0, r3)
        L3d:
            if (r1 == 0) goto La0
            java.util.Iterator r7 = r7.iterator()
        L43:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r7.next()
            f94.d r0 = (f94.d) r0
            int r2 = r0.f227537b
            android.graphics.Bitmap r0 = r0.f227536a
            org.libpag.PAGImage r0 = org.libpag.PAGImage.FromBitmap(r0)
            r1.replaceImage(r2, r0)
            goto L43
        L5b:
            r6.setComposition(r1)
            goto La0
        L5f:
            com.tencent.mm.rfx.RfxPagFile r1 = r6.getRfxComposition()
            if (r1 == 0) goto L73
            java.lang.String r4 = r1.path()
            kotlin.jvm.internal.o.f(r4, r2)
            boolean r0 = wk5.i0.l(r4, r3, r0)
            if (r0 == 0) goto L73
            goto L7f
        L73:
            android.content.Context r0 = r5.getContext()
            android.content.res.AssetManager r0 = r0.getAssets()
            com.tencent.mm.rfx.RfxPagFile r1 = com.tencent.mm.rfx.RfxPagFile.Load(r0, r3)
        L7f:
            if (r1 == 0) goto La0
            java.util.Iterator r7 = r7.iterator()
        L85:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r7.next()
            f94.d r0 = (f94.d) r0
            int r2 = r0.f227537b
            android.graphics.Bitmap r0 = r0.f227536a
            com.tencent.mm.rfx.RfxPagImage r0 = com.tencent.mm.rfx.RfxPagImage.FromBitmap(r0)
            r1.replaceImage(r2, r0)
            goto L85
        L9d:
            r6.setComposition(r1)
        La0:
            r7 = 1
            r6.setRepeatCount(r7)
            r6.g()
            r6.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.widget.TingCategoryView.d(com.tencent.mm.view.MMPAGView, java.util.List):void");
    }

    public final void e(String str, Bitmap bitmap) {
        t tVar = (t) n0.c(t.class);
        if (str == null) {
            str = "";
        }
        View view = this.f164892r;
        if (view == null) {
            o.o("mTingCategoryPagCoverBg");
            throw null;
        }
        ((m0) tVar).Na(str, view, bitmap, new j(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(com.tencent.mm.view.MMPAGView r6, android.graphics.Bitmap r7) {
        /*
            r5 = this;
            r0 = 0
            r6.setVisibility(r0)
            boolean r1 = r6.f()
            if (r1 == 0) goto Ld
            r6.n()
        Ld:
            boolean r1 = r6.getUseRfx()
            java.lang.String r2 = "path(...)"
            java.lang.String r3 = "pag_cover_master_piece.pag"
            if (r1 != 0) goto L4a
            org.libpag.PAGComposition r1 = r6.getComposition()
            boolean r4 = r1 instanceof org.libpag.PAGFile
            if (r4 == 0) goto L31
            org.libpag.PAGFile r1 = (org.libpag.PAGFile) r1
            java.lang.String r4 = r1.path()
            kotlin.jvm.internal.o.f(r4, r2)
            boolean r2 = wk5.i0.l(r4, r3, r0)
            if (r2 == 0) goto L31
            goto L3d
        L31:
            android.content.Context r1 = r5.getContext()
            android.content.res.AssetManager r1 = r1.getAssets()
            org.libpag.PAGFile r1 = org.libpag.PAGFile.Load(r1, r3)
        L3d:
            if (r1 == 0) goto L76
            org.libpag.PAGImage r7 = org.libpag.PAGImage.FromBitmap(r7)
            r1.replaceImage(r0, r7)
            r6.setComposition(r1)
            goto L76
        L4a:
            com.tencent.mm.rfx.RfxPagFile r1 = r6.getRfxComposition()
            if (r1 == 0) goto L5e
            java.lang.String r4 = r1.path()
            kotlin.jvm.internal.o.f(r4, r2)
            boolean r2 = wk5.i0.l(r4, r3, r0)
            if (r2 == 0) goto L5e
            goto L6a
        L5e:
            android.content.Context r1 = r5.getContext()
            android.content.res.AssetManager r1 = r1.getAssets()
            com.tencent.mm.rfx.RfxPagFile r1 = com.tencent.mm.rfx.RfxPagFile.Load(r1, r3)
        L6a:
            if (r1 == 0) goto L76
            com.tencent.mm.rfx.RfxPagImage r7 = com.tencent.mm.rfx.RfxPagImage.FromBitmap(r7)
            r1.replaceImage(r0, r7)
            r6.setComposition(r1)
        L76:
            r7 = 1
            r6.setRepeatCount(r7)
            r6.g()
            r6.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.widget.TingCategoryView.f(com.tencent.mm.view.MMPAGView, android.graphics.Bitmap):void");
    }

    public final void g(b96 tingCategoryViewData) {
        o.g(tingCategoryViewData, "tingCategoryViewData");
        TextView textView = this.f164886i;
        if (textView == null) {
            o.o("mTingCategoryTitle");
            throw null;
        }
        textView.setText(tingCategoryViewData.f395379d);
        TextView textView2 = this.f164886i;
        if (textView2 == null) {
            o.o("mTingCategoryTitle");
            throw null;
        }
        textView2.setTextColor(getContext().getResources().getColor(R.color.FG_0));
        String str = tingCategoryViewData.f395380e;
        if (str == null) {
            str = "";
        }
        boolean z16 = true;
        if (str.length() > 0) {
            TextView textView3 = this.f164887m;
            if (textView3 == null) {
                o.o("mTingCategoryDesc");
                throw null;
            }
            textView3.setText(str);
            TextView textView4 = this.f164887m;
            if (textView4 == null) {
                o.o("mTingCategoryDesc");
                throw null;
            }
            textView4.setVisibility(0);
        } else {
            TextView textView5 = this.f164887m;
            if (textView5 == null) {
                o.o("mTingCategoryDesc");
                throw null;
            }
            textView5.setText("");
            TextView textView6 = this.f164887m;
            if (textView6 == null) {
                o.o("mTingCategoryDesc");
                throw null;
            }
            textView6.setVisibility(8);
        }
        TextView textView7 = this.f164887m;
        if (textView7 == null) {
            o.o("mTingCategoryDesc");
            throw null;
        }
        textView7.setTextColor(getContext().getResources().getColor(R.color.FG_1));
        View view = this.f164893s;
        if (view == null) {
            o.o("mTingTopicUGCHashLogo");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ting/widget/TingCategoryView", "updateCover", "(Lcom/tencent/mm/protocal/protobuf/TingCategoryViewData;Lcom/tencent/mm/sdk/platformtools/IMakeSureUIThread;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/ting/widget/TingCategoryView", "updateCover", "(Lcom/tencent/mm/protocal/protobuf/TingCategoryViewData;Lcom/tencent/mm/sdk/platformtools/IMakeSureUIThread;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i16 = tingCategoryViewData.f395382g;
        if (i16 == 0) {
            View view2 = this.f164884g;
            if (view2 == null) {
                o.o("mTingCategoryCover");
                throw null;
            }
            b(view2);
            ImageView imageView = this.f164884g;
            if (imageView == null) {
                o.o("mTingCategoryCover");
                throw null;
            }
            c(imageView, tingCategoryViewData, null);
        } else if (i16 == 1) {
            View view3 = this.f164885h;
            if (view3 == null) {
                o.o("mTingCategoryRoundCover");
                throw null;
            }
            b(view3);
            ImageView imageView2 = this.f164885h;
            if (imageView2 == null) {
                o.o("mTingCategoryRoundCover");
                throw null;
            }
            c(imageView2, tingCategoryViewData, null);
        } else if (i16 == 4) {
            View view4 = this.f164884g;
            if (view4 == null) {
                o.o("mTingCategoryCover");
                throw null;
            }
            b(view4);
            ImageView imageView3 = this.f164884g;
            if (imageView3 == null) {
                o.o("mTingCategoryCover");
                throw null;
            }
            c(imageView3, tingCategoryViewData, null);
            View view5 = this.f164893s;
            if (view5 == null) {
                o.o("mTingTopicUGCHashLogo");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/ting/widget/TingCategoryView", "updateCover", "(Lcom/tencent/mm/protocal/protobuf/TingCategoryViewData;Lcom/tencent/mm/sdk/platformtools/IMakeSureUIThread;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view5, "com/tencent/mm/plugin/ting/widget/TingCategoryView", "updateCover", "(Lcom/tencent/mm/protocal/protobuf/TingCategoryViewData;Lcom/tencent/mm/sdk/platformtools/IMakeSureUIThread;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view6 = this.f164889o;
            if (view6 == null) {
                o.o("mTingCategoryPagLayout");
                throw null;
            }
            b(view6);
            m2.j("MicroMsg.TingCategoryView", "updatePagCoverTitle title: " + tingCategoryViewData.f395383h, null);
            TextView textView8 = this.f164891q;
            if (textView8 == null) {
                o.o("mTingCategoryPagCoverTitle");
                throw null;
            }
            textView8.setText(tingCategoryViewData.f395383h);
            if (tingCategoryViewData.f395382g == 3) {
                MMPAGView mMPAGView = this.f164890p;
                if (mMPAGView == null) {
                    o.o("mTingCategoryPagCover");
                    throw null;
                }
                RelativeLayout relativeLayout = this.f164889o;
                if (relativeLayout == null) {
                    o.o("mTingCategoryPagLayout");
                    throw null;
                }
                relativeLayout.setBackgroundColor(getResources().getColor(R.color.a8t));
                LinkedList linkedList = new LinkedList();
                linkedList.add(new d(null, 0));
                linkedList.add(new d(null, 1));
                linkedList.add(new d(null, 2));
                d(mMPAGView, linkedList);
                m2.j("MicroMsg.TingCategoryView", "loadTingCategoryPagCover", null);
                LinkedList covers = tingCategoryViewData.f395386n;
                o.f(covers, "covers");
                int i17 = 0;
                for (Object obj : covers) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        c0.p();
                        throw null;
                    }
                    String str2 = (String) obj;
                    if (i17 == 0) {
                        e(str2, null);
                    }
                    t tVar = (t) n0.c(t.class);
                    o.d(str2);
                    ((m0) tVar).Ia(str2, null, new h(this, mMPAGView, i17, str2));
                    i17 = i18;
                }
            } else {
                MMPAGView mMPAGView2 = this.f164890p;
                if (mMPAGView2 == null) {
                    o.o("mTingCategoryPagCover");
                    throw null;
                }
                RelativeLayout relativeLayout2 = this.f164889o;
                if (relativeLayout2 == null) {
                    o.o("mTingCategoryPagLayout");
                    throw null;
                }
                relativeLayout2.setBackgroundColor(getResources().getColor(R.color.a8t));
                f(mMPAGView2, null);
                String str3 = tingCategoryViewData.f395385m;
                String str4 = !(str3 == null || str3.length() == 0) && w6.k(tingCategoryViewData.f395385m) ? tingCategoryViewData.f395385m : tingCategoryViewData.f395381f;
                m2.j("MicroMsg.TingCategoryView", "loadTingCategoryPagCover coverUrl: %s", str4);
                e(tingCategoryViewData.f395381f, null);
                t tVar2 = (t) n0.c(t.class);
                o.d(str4);
                ((m0) tVar2).Ia(str4, null, new i(this, tingCategoryViewData, mMPAGView2));
            }
        }
        String str5 = tingCategoryViewData.f395384i;
        if (str5 != null && str5.length() != 0) {
            z16 = false;
        }
        if (z16) {
            ImageView imageView4 = this.f164888n;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
                return;
            } else {
                o.o("mTingCategoryAuthorAvatar");
                throw null;
            }
        }
        ImageView imageView5 = this.f164888n;
        if (imageView5 == null) {
            o.o("mTingCategoryAuthorAvatar");
            throw null;
        }
        imageView5.setVisibility(0);
        t tVar3 = (t) n0.c(t.class);
        o.d(str5);
        ImageView imageView6 = this.f164888n;
        if (imageView6 == null) {
            o.o("mTingCategoryAuthorAvatar");
            throw null;
        }
        ((m0) tVar3).Fa(str5, imageView6, 0, null);
    }

    public final String getAccessibilityDesc() {
        StringBuffer stringBuffer = new StringBuffer(",");
        TextView textView = this.f164886i;
        if (textView == null) {
            o.o("mTingCategoryTitle");
            throw null;
        }
        CharSequence text = textView.getText();
        if (!(text == null || text.length() == 0)) {
            StringBuilder sb6 = new StringBuilder();
            TextView textView2 = this.f164886i;
            if (textView2 == null) {
                o.o("mTingCategoryTitle");
                throw null;
            }
            sb6.append((Object) textView2.getText());
            sb6.append(',');
            stringBuffer.append(sb6.toString());
        }
        TextView textView3 = this.f164887m;
        if (textView3 == null) {
            o.o("mTingCategoryDesc");
            throw null;
        }
        CharSequence text2 = textView3.getText();
        if (!(text2 == null || text2.length() == 0)) {
            StringBuilder sb7 = new StringBuilder();
            TextView textView4 = this.f164887m;
            if (textView4 == null) {
                o.o("mTingCategoryDesc");
                throw null;
            }
            sb7.append((Object) textView4.getText());
            sb7.append(',');
            stringBuffer.append(sb7.toString());
        }
        String string = stringBuffer.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final void setContainerBackgroundColor(int i16) {
        View view = this.f164883f;
        if (view != null) {
            view.setBackgroundColor(i16);
        } else {
            o.o("mTingCategoryContainer");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TingCategoryView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.cornerRadius = oh5.h.a(new e(this));
        this.coverSize = oh5.h.a(new f(this));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f45561d10, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.f43492o95);
        o.f(viewFindViewById, "findViewById(...)");
        this.f164883f = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.o96);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f164884g = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.o9c);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f164885h = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.o9d);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f164886i = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.o98);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f164887m = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.f43491o94);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f164888n = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.o9a);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f164889o = (RelativeLayout) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.o99);
        ((MMPAGView) viewFindViewById8).o(c1.f378898a.g(new RepairerConfigRfxTingSwitch()) == 1);
        o.f(viewFindViewById8, "apply(...)");
        this.f164890p = (MMPAGView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.o9b);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f164891q = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.o9_);
        o.f(viewFindViewById10, "findViewById(...)");
        this.f164892r = viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.qxa);
        o.f(viewFindViewById11, "findViewById(...)");
        this.f164893s = viewFindViewById11;
        setClipToOutline(true);
        setOutlineProvider(new f94.g(this));
    }
}
