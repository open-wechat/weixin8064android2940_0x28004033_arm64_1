package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ju extends co2.h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ru f126807b;

    public ju(ru ruVar) {
        this.f126807b = ruVar;
    }

    @Override // co2.i
    public void b(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        ru ruVar = this.f126807b;
        com.tencent.mm.sdk.platformtools.m2.j(ruVar.f127694o, "onDrawerClose", null);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).t4(ruVar.f127688f);
    }

    @Override // co2.i
    public void c(bo2.q layout) {
        com.tencent.mm.plugin.finder.activity.poi.uic.u0 u0Var;
        ViewGroup.LayoutParams layoutParams;
        kotlin.jvm.internal.o.g(layout, "layout");
        ru ruVar = this.f126807b;
        com.tencent.mm.sdk.platformtools.m2.j(ruVar.f127694o, "onDrawerExpand", null);
        VASCommonFragment vASCommonFragment = ruVar.f127688f;
        if (vASCommonFragment != null && (u0Var = (com.tencent.mm.plugin.finder.activity.poi.uic.u0) d05.z.f207384a.b(vASCommonFragment).e(com.tencent.mm.plugin.finder.activity.poi.uic.u0.class)) != null) {
            u0Var.R = 1;
            ViewGroup viewGroup = u0Var.H;
            if (viewGroup != null) {
                viewGroup.setVisibility(u0Var.S != q22.a.f332538d ? 8 : 0);
            }
            ViewGroup viewGroup2 = u0Var.G;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            ViewGroup viewGroup3 = u0Var.H;
            if (viewGroup3 != null) {
                viewGroup3.setAlpha(1.0f);
            }
            ViewGroup viewGroup4 = u0Var.G;
            if (viewGroup4 != null) {
                viewGroup4.setAlpha(1.0f);
            }
            ViewGroup viewGroup5 = u0Var.H;
            if (viewGroup5 != null) {
                viewGroup5.setScaleX(1.0f);
            }
            ViewGroup viewGroup6 = u0Var.H;
            if (viewGroup6 != null) {
                viewGroup6.setScaleY(1.0f);
            }
            ViewGroup viewGroup7 = u0Var.H;
            if (viewGroup7 != null && (layoutParams = viewGroup7.getLayoutParams()) != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.gravity = 8388613;
                layoutParams2.bottomMargin = 0;
                ViewGroup viewGroup8 = u0Var.H;
                if (viewGroup8 != null) {
                    viewGroup8.setLayoutParams(layoutParams2);
                }
            }
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        VASCommonFragment vASCommonFragment2 = ruVar.f127688f;
        VASActivity vASActivity = vASCommonFragment2 != null ? vASCommonFragment2.f197740p : null;
        String str = ruVar.f127700u;
        if (str == null) {
            str = "";
        }
        ((kq1.a) vVar).hc("expand_half_page", vASActivity, ph5.b1.d(new oh5.l("poiid", str)), 27051);
    }

    @Override // co2.i
    public void d(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        ru ruVar = this.f126807b;
        com.tencent.mm.sdk.platformtools.m2.j(ruVar.f127694o, "onDrawerOpen", null);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).d1(ruVar.f127688f);
        bo2.q qVar = ruVar.f127689g;
        if (qVar != null) {
            qVar.u(false);
        }
    }

    @Override // co2.i
    public void e(bo2.q layout) {
        ViewGroup.LayoutParams layoutParams;
        kotlin.jvm.internal.o.g(layout, "layout");
        ru ruVar = this.f126807b;
        com.tencent.mm.sdk.platformtools.m2.j(ruVar.f127694o, "onDrawerPeek", null);
        bo2.q qVar = ruVar.f127689g;
        if (qVar != null) {
            qVar.u(true);
        }
        VASCommonFragment vASCommonFragment = ruVar.f127688f;
        if (vASCommonFragment != null) {
            d05.z zVar = d05.z.f207384a;
            com.tencent.mm.plugin.finder.activity.poi.uic.m1 m1Var = (com.tencent.mm.plugin.finder.activity.poi.uic.m1) zVar.b(vASCommonFragment).e(com.tencent.mm.plugin.finder.activity.poi.uic.m1.class);
            if (m1Var != null) {
                m1Var.F = 0L;
                m1Var.C4();
                m1Var.B4();
            }
            com.tencent.mm.plugin.finder.activity.poi.uic.u0 u0Var = (com.tencent.mm.plugin.finder.activity.poi.uic.u0) zVar.b(vASCommonFragment).e(com.tencent.mm.plugin.finder.activity.poi.uic.u0.class);
            if (u0Var != null) {
                u0Var.R = 2;
                ViewGroup viewGroup = u0Var.G;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                ViewGroup viewGroup2 = u0Var.H;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                ViewGroup viewGroup3 = u0Var.H;
                if (viewGroup3 != null) {
                    viewGroup3.setAlpha(1.0f);
                }
                ViewGroup viewGroup4 = u0Var.H;
                if (viewGroup4 != null) {
                    viewGroup4.setScaleX(u0Var.S != q22.a.f332538d ? 1.1f : 1.3f);
                }
                ViewGroup viewGroup5 = u0Var.H;
                if (viewGroup5 != null) {
                    viewGroup5.setScaleY(u0Var.S == q22.a.f332538d ? 1.3f : 1.1f);
                }
                ViewGroup viewGroup6 = u0Var.H;
                if (viewGroup6 != null && (layoutParams = viewGroup6.getLayoutParams()) != null) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.gravity = 17;
                    layoutParams2.bottomMargin = is4.a.a(u0Var.getActivity(), 6.0f);
                    ViewGroup viewGroup7 = u0Var.H;
                    if (viewGroup7 != null) {
                        viewGroup7.setLayoutParams(layoutParams2);
                    }
                }
                if (u0Var.S != q22.a.f332538d) {
                    View view = u0Var.E;
                    if (view != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC", "onDrawerPeek", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC", "onDrawerPeek", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    LinearLayout linearLayout = (LinearLayout) u0Var.getActivity().findViewById(R.id.qal);
                    if (linearLayout != null) {
                        ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        ((LinearLayout.LayoutParams) layoutParams3).topMargin = is4.a.a(u0Var.getActivity(), 2.0f);
                    }
                }
            }
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            VASCommonFragment vASCommonFragment2 = ruVar.f127688f;
            VASActivity vASActivity = vASCommonFragment2 != null ? vASCommonFragment2.f197740p : null;
            String str = ruVar.f127700u;
            if (str == null) {
                str = "";
            }
            ((kq1.a) vVar).hc("fold_half_page", vASActivity, ph5.b1.d(new oh5.l("poiid", str)), 27051);
        }
    }

    @Override // co2.i
    public void g(bo2.q layout, float f16, String source) {
        com.tencent.mm.plugin.finder.activity.poi.uic.u0 u0Var;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.g(layout, f16, source);
        float borderExpand = ((f16 - layout.getBorderExpand()) * 1.0f) / (layout.getBorderClose() - layout.getBorderExpand());
        if (borderExpand < 0.0f) {
            borderExpand = 0.0f;
        }
        if (borderExpand > 1.0f) {
            borderExpand = 1.0f;
        }
        ru ruVar = this.f126807b;
        String str = ruVar.f127694o;
        bo2.q qVar = ruVar.f127689g;
        if (qVar != null) {
            qVar.u(false);
        }
        VASCommonFragment vASCommonFragment = ruVar.f127688f;
        if (vASCommonFragment == null || (u0Var = (com.tencent.mm.plugin.finder.activity.poi.uic.u0) d05.z.f207384a.b(vASCommonFragment).e(com.tencent.mm.plugin.finder.activity.poi.uic.u0.class)) == null) {
            return;
        }
        int i16 = (int) (100 * borderExpand);
        if (i16 < 25) {
            ViewGroup viewGroup = u0Var.G;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            ViewGroup viewGroup2 = u0Var.H;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(u0Var.S != q22.a.f332538d ? 8 : 0);
            }
            ViewGroup viewGroup3 = u0Var.G;
            if (viewGroup3 != null) {
                viewGroup3.setAlpha(1.0f);
            }
            ViewGroup viewGroup4 = u0Var.H;
            if (viewGroup4 != null) {
                viewGroup4.setAlpha(1.0f);
            }
        } else {
            if (25 <= i16 && i16 < 51) {
                float f17 = (0.5f - borderExpand) * 4.0f;
                if (i16 < u0Var.M || u0Var.R == 3) {
                    ViewGroup viewGroup5 = u0Var.G;
                    if (viewGroup5 != null) {
                        viewGroup5.setVisibility(0);
                    }
                    ViewGroup viewGroup6 = u0Var.H;
                    if (viewGroup6 != null) {
                        viewGroup6.setScaleX(1.0f);
                    }
                    ViewGroup viewGroup7 = u0Var.H;
                    if (viewGroup7 != null) {
                        viewGroup7.setScaleY(1.0f);
                    }
                    ViewGroup viewGroup8 = u0Var.H;
                    if (viewGroup8 != null && (layoutParams2 = viewGroup8.getLayoutParams()) != null) {
                        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                        layoutParams3.gravity = 8388613;
                        layoutParams3.bottomMargin = 0;
                        ViewGroup viewGroup9 = u0Var.H;
                        if (viewGroup9 != null) {
                            viewGroup9.setLayoutParams(layoutParams3);
                        }
                    }
                    if (u0Var.S != q22.a.f332538d) {
                        ViewGroup viewGroup10 = u0Var.H;
                        if (viewGroup10 != null) {
                            viewGroup10.setVisibility(8);
                        }
                        View view = u0Var.E;
                        if (view != null) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(8);
                            Collections.reverse(arrayList);
                            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC", "onTranslationChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC", "onTranslationChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                    }
                }
                ViewGroup viewGroup11 = u0Var.G;
                if (viewGroup11 != null) {
                    viewGroup11.setAlpha(f17);
                }
                ViewGroup viewGroup12 = u0Var.H;
                if (viewGroup12 != null) {
                    viewGroup12.setAlpha(f17);
                }
            } else if (i16 > 50) {
                ViewGroup viewGroup13 = u0Var.G;
                if (viewGroup13 != null) {
                    viewGroup13.setVisibility(8);
                }
                ViewGroup viewGroup14 = u0Var.H;
                if (viewGroup14 != null) {
                    viewGroup14.setVisibility(0);
                }
                ViewGroup viewGroup15 = u0Var.H;
                if (viewGroup15 != null) {
                    viewGroup15.setAlpha((borderExpand - 0.5f) * 4.0f);
                }
                ViewGroup viewGroup16 = u0Var.H;
                if (viewGroup16 != null) {
                    viewGroup16.setScaleX(u0Var.S != q22.a.f332538d ? 1.1f : 1.3f);
                }
                ViewGroup viewGroup17 = u0Var.H;
                if (viewGroup17 != null) {
                    viewGroup17.setScaleY(u0Var.S == q22.a.f332538d ? 1.3f : 1.1f);
                }
                ViewGroup viewGroup18 = u0Var.H;
                if (viewGroup18 != null && (layoutParams = viewGroup18.getLayoutParams()) != null) {
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams4.gravity = 17;
                    layoutParams4.bottomMargin = is4.a.a(u0Var.getActivity(), 6.0f);
                    ViewGroup viewGroup19 = u0Var.H;
                    if (viewGroup19 != null) {
                        viewGroup19.setLayoutParams(layoutParams4);
                    }
                }
            }
        }
        int i17 = u0Var.M;
        if (i16 == i17) {
            i16 = i17;
        }
        u0Var.M = i16;
    }
}
