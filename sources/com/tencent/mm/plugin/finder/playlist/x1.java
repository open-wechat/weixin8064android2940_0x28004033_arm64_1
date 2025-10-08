package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.component.f4;
import com.tencent.mm.plugin.finder.viewmodel.component.pg;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.List;
import java.util.Map;
import pp2.ia;
import pp2.j8;
import wq4.q04;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class x1 extends UIComponent implements j8 {

    /* renamed from: d */
    public boolean f115585d;

    /* renamed from: e */
    public final oh5.g f115586e;

    /* renamed from: f */
    public boolean f115587f;

    /* renamed from: g */
    public final List f115588g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f115586e = oh5.h.a(new w1(this));
        this.f115587f = getActivity().getIntent().getBooleanExtra("KEY_OPEN_PLAYLIST_DRAWER", false);
        this.f115588g = ph5.c0.i(39, 1, 8, 32, 33, 172);
    }

    public final void B3(com.tencent.mm.plugin.finder.feed.j8 contract, c75.s0 holder, BaseFinderFeed item) {
        int i16;
        kotlin.jvm.internal.o.g(contract, "contract");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (!((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode() && this.f115587f) {
            this.f115587f = false;
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            f4 f4Var = (f4) zVar.a((AppCompatActivity) context).a(f4.class);
            yx yxVar = contract instanceof yx ? (yx) contract : null;
            f4Var.K3(yxVar != null ? yxVar.f105315h : null, item, holder, C3());
            FinderItem feedObject = item.getFeedObject();
            int adapterPosition = holder.getAdapterPosition();
            int iC = nk.c(context);
            Point pointB = nk.b(a3.f181960a);
            int i17 = pointB.x;
            int i18 = pointB.y;
            System.nanoTime();
            boolean z16 = oj.y() || oj.Q() || oj.A();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (z16) {
                i16 = i18 - iC;
            } else {
                if (i18 >= i17) {
                    i17 = i18;
                }
                i16 = i17 - iC;
            }
            F3(feedObject, 1, adapterPosition, (int) (i16 * eo2.a.f222480a.a(context)), null);
            getActivity().getIntent().putExtra("KEY_OPEN_PLAYLIST_DRAWER", false);
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((pg) zVar.a(activity).a(pg.class)).I3(getActivity().getIntent().getExtras());
        }
    }

    public final FinderPlayListDrawer C3() {
        return (FinderPlayListDrawer) this.f115586e.getValue();
    }

    public final Map D3(long j16, ss0 ss0Var, int i16) {
        if (ss0Var != null) {
            return ph5.c1.j(new oh5.l("collection_id", ah0.v.t(ss0Var.getLong(0))), new oh5.l("feed_location_id", Integer.valueOf(i16)), new oh5.l("feed_id", ah0.v.t(j16)));
        }
        return null;
    }

    public final void E3(c75.s0 holder, BaseFinderFeed item) {
        ss0 ss0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        zd2 object_extend = item.getFeedObject().getFeedObject().getObject_extend();
        if ((object_extend != null ? (ss0) object_extend.getCustom(0) : null) != null) {
            StringBuilder sb6 = new StringBuilder("onFeedFocused hit collection jumper expt, collectionName=");
            zd2 object_extend2 = item.getFeedObject().getFeedObject().getObject_extend();
            sb6.append((object_extend2 == null || (ss0Var = (ss0) object_extend2.getCustom(0)) == null) ? null : ss0Var.getString(1));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawerUIC", sb6.toString(), null);
            a20 a20Var = a20.f118939a;
            ((o32.g) ((oh5.n) a20.Va).getValue()).j();
        }
    }

    public final void F3(FinderItem feedObj, int i16, int i17, int i18, ss0 ss0Var) {
        ss0 ss0Var2;
        ss0 ss0Var3;
        String strConcat;
        x1 x1Var;
        ss0 ss0Var4;
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        FinderPlayListDrawer finderPlayListDrawerC3 = C3();
        if (finderPlayListDrawerC3 != null) {
            fk2.x1 x1Var2 = fk2.x1.f230685a;
            long id6 = feedObj.getId();
            if (ss0Var == null) {
                zd2 object_extend = feedObj.getFeedObject().getObject_extend();
                if (object_extend != null) {
                    ss0Var4 = (ss0) object_extend.getCustom(0);
                    x1Var = this;
                } else {
                    x1Var = this;
                    ss0Var4 = null;
                }
            } else {
                x1Var = this;
                ss0Var4 = ss0Var;
            }
            fk2.x1.l(x1Var2, finderPlayListDrawerC3, "choose_collection_half_view", 0, 0, x1Var.D3(id6, ss0Var4, i17), null, 44, null);
        }
        if (ss0Var == null) {
            zd2 object_extend2 = feedObj.getFeedObject().getObject_extend();
            ss0Var2 = object_extend2 != null ? (ss0) object_extend2.getCustom(0) : null;
        } else {
            ss0Var2 = ss0Var;
        }
        if (ss0Var2 != null) {
            String string = ss0Var2.getString(3);
            if (string == null || string.length() == 0) {
                q04 q04Var = (q04) ph5.n0.X(feedObj.getMediaList());
                String str = "";
                if (q04Var != null) {
                    String string2 = q04Var.getString(16);
                    if (string2 == null || string2.length() == 0) {
                        String string3 = q04Var.getString(1);
                        boolean z16 = x8.f182599a;
                        if (string3 == null) {
                            string3 = "";
                        }
                        String string4 = q04Var.getString(19);
                        if (string4 == null) {
                            string4 = "";
                        }
                        strConcat = string3.concat(string4);
                    } else {
                        String string5 = q04Var.getString(16);
                        boolean z17 = x8.f182599a;
                        if (string5 == null) {
                            string5 = "";
                        }
                        String string6 = q04Var.getString(20);
                        if (string6 == null) {
                            string6 = "";
                        }
                        strConcat = string5.concat(string6);
                    }
                    if (strConcat != null) {
                        str = strConcat;
                    }
                }
                ss0Var2.set(3, str);
            }
            ss0Var3 = ss0Var2;
        } else {
            ss0Var3 = null;
        }
        FinderPlayListDrawer finderPlayListDrawerC32 = C3();
        if (finderPlayListDrawerC32 != null) {
            finderPlayListDrawerC32.w(new e2(feedObj.getId(), feedObj.getObjectNonceId(), kotlin.jvm.internal.o.b(feedObj.getUserName(), np2.c.e(getContext())), ss0Var3, j42.p.a(feedObj.getFeedObject()), feedObj.getUserName()), i16, i17, i18);
        }
    }

    public final FinderPlayListDrawer G3() {
        if (this.f115585d) {
            return C3();
        }
        return null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        FinderPlayListDrawer finderPlayListDrawerG3 = G3();
        if (!(finderPlayListDrawerG3 != null && finderPlayListDrawerG3.q())) {
            return false;
        }
        FinderPlayListDrawer finderPlayListDrawerG32 = G3();
        if (finderPlayListDrawerG32 != null) {
            finderPlayListDrawerG32.u();
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (((Boolean) a20.f118939a.V().p()).booleanValue()) {
            return;
        }
        C3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        FinderPlayListDrawer finderPlayListDrawerG3 = G3();
        if (finderPlayListDrawerG3 != null) {
            finderPlayListDrawerG3.b();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        G3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        G3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f115586e = oh5.h.a(new w1(this));
        this.f115587f = getActivity().getIntent().getBooleanExtra("KEY_OPEN_PLAYLIST_DRAWER", false);
        this.f115588g = ph5.c0.i(39, 1, 8, 32, 33, 172);
    }
}
