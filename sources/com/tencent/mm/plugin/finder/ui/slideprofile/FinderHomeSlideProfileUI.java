package com.tencent.mm.plugin.finder.ui.slideprofile;

import ah0.v;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.i2;
import androidx.lifecycle.n;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.live.viewmodel.q9;
import com.tencent.mm.plugin.finder.profile.uic.n2;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import d05.z;
import fk2.f3;
import h42.c;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n45.a;
import o32.g;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.k9;
import pp2.s8;
import wk5.i0;
import wq4.al2;
import wq4.mj;
import wq4.ss0;
import wq4.zd2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/slideprofile/FinderHomeSlideProfileUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderFeedDetailUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderHomeSlideProfileUI extends MMFinderFeedDetailUI {

    /* renamed from: q */
    public FinderItem f122080q;

    /* renamed from: r */
    public boolean f122081r;

    /* renamed from: s */
    public int f122082s = -1;

    /* renamed from: t */
    public VASCommonFragment f122083t;

    /* renamed from: u */
    public boolean f122084u;

    public static final void T6(FinderHomeSlideProfileUI finderHomeSlideProfileUI, int i16) {
        VASActivity vASActivity;
        if (finderHomeSlideProfileUI.X6() && i16 != finderHomeSlideProfileUI.f122082s) {
            if (i16 == 0) {
                VASCommonFragment vASCommonFragment = finderHomeSlideProfileUI.f122083t;
                if (vASCommonFragment != null && (vASActivity = vASCommonFragment.f197740p) != null) {
                    z zVar = z.f207384a;
                    if (((n2) zVar.a(vASActivity).a(n2.class)).f117158r == 0) {
                        ((n2) zVar.a(vASActivity).a(n2.class)).f117158r = 2;
                    }
                }
                finderHomeSlideProfileUI.Z6(true);
                finderHomeSlideProfileUI.Y6(false);
                m2.j("FinderHomeSlideProfileUI", "total focus to timeline", null);
            } else if (i16 == 1) {
                finderHomeSlideProfileUI.Z6(false);
                finderHomeSlideProfileUI.Y6(true);
                m2.j("FinderHomeSlideProfileUI", "start focus to profile", null);
            }
            finderHomeSlideProfileUI.f122082s = i16;
        }
    }

    public static VASCommonFragment V6(FinderHomeSlideProfileUI finderHomeSlideProfileUI, String str, Intent intent, boolean z16, boolean z17, Class cls, int i16, Object obj) throws ClassNotFoundException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProfileVASFragment");
        }
        if ((i16 & 2) != 0) {
            intent = null;
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        if ((i16 & 8) != 0) {
            z17 = false;
        }
        if ((i16 & 16) != 0) {
            cls = VASCommonFragment.class;
        }
        finderHomeSlideProfileUI.getClass();
        Class<?> cls2 = Class.forName(str);
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra(VASActivity.KEY_CLS, cls2);
        intent.putExtra(VASActivity.KEY_DISABLE_COMMON_AREA_CONTROL, true);
        intent.putExtra(VASActivity.KEY_IS_FRAGMENT_MODE, false);
        intent.putExtra(VASActivity.KEY_DISABLE_ACTIVITY_SWIPE_BACK, z16);
        intent.putExtra(VASActivity.KEY_VAS_LAUNCHER_ENTER_PAGE, z17);
        if (intent.getComponent() == null) {
            intent.setClass(a3.f181960a, cls2);
        }
        VASCommonFragment vASCommonFragmentA = VASCommonFragment.Q.a(intent, cls);
        o.f(vASCommonFragmentA, "newInstance(...)");
        return vASCommonFragmentA;
    }

    public final void U6(FinderItem item) throws JSONException {
        o.g(item, "item");
        m2.j("FinderHomeSlideProfileUI", "bindCurrentFeed: " + item.getId(), null);
        FinderPagerView finderPagerView = (FinderPagerView) findViewById(R.id.t99);
        if (finderPagerView != null) {
            finderPagerView.setEnableHorizontallyScroll(true);
        }
        if (this.f122084u) {
            a7(true);
            this.f122084u = false;
        }
        this.f122080q = item;
        if (this.f122083t != null) {
            m2.j("FinderHomeSlideProfileUI", "bindCurrentFeed, reset profileFragment", null);
            VASCommonFragment vASCommonFragment = this.f122083t;
            if (vASCommonFragment != null) {
                i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
                i2VarBeginTransaction.j(vASCommonFragment);
                i2VarBeginTransaction.e();
            }
            this.f122083t = null;
            this.f122081r = false;
        }
        a7(false);
    }

    public final boolean W6() {
        VASActivity vASActivity;
        FinderPagerView finderPagerView = (FinderPagerView) findViewById(R.id.t99);
        if (this.f122082s != 1 || finderPagerView == null) {
            return false;
        }
        VASCommonFragment vASCommonFragment = this.f122083t;
        if (vASCommonFragment != null && (vASActivity = vASCommonFragment.f197740p) != null) {
            ((n2) z.f207384a.a(vASActivity).a(n2.class)).f117158r = 4;
        }
        finderPagerView.b();
        return true;
    }

    public final boolean X6() {
        int a16 = getA();
        return a16 == 20 || a16 == 25 || a16 == 172 || a16 == 38;
    }

    public final void Y6(boolean z16) {
        if (!z16) {
            SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
            if (swipeBackLayout != null) {
                swipeBackLayout.setEnableGesture(true);
            }
            VASCommonFragment vASCommonFragment = this.f122083t;
            if (vASCommonFragment != null) {
                if (!o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (vASCommonFragment.f197752e != 2) {
                    m2.j(vASCommonFragment.getF197751d(), "[onViewUnFocused] " + vASCommonFragment.getClass().getSimpleName() + '@' + vASCommonFragment.hashCode(), null);
                    Iterator it = vASCommonFragment.f197753f.iterator();
                    while (it.hasNext()) {
                        ((UIComponent) it.next()).onUserVisibleUnFocused();
                    }
                    vASCommonFragment.f197752e = 2;
                    return;
                }
                return;
            }
            return;
        }
        m2.j("FinderHomeSlideProfileUI", "try resume", null);
        if (this.f122081r) {
            m2.j("FinderHomeSlideProfileUI", "resume, alreadyBindFragment", null);
        } else {
            VASCommonFragment vASCommonFragment2 = this.f122083t;
            if (vASCommonFragment2 == null) {
                m2.j("FinderHomeSlideProfileUI", "resume, profileFragment is null", null);
                this.f122084u = true;
            } else {
                i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
                i2VarBeginTransaction.m(vASCommonFragment2, n.RESUMED);
                i2VarBeginTransaction.e();
                this.f122081r = true;
                m2.j("FinderHomeSlideProfileUI", "resume success", null);
            }
        }
        SwipeBackLayout swipeBackLayout2 = getSwipeBackLayout();
        if (swipeBackLayout2 != null) {
            swipeBackLayout2.setEnableGesture(false);
        }
        VASCommonFragment vASCommonFragment3 = this.f122083t;
        if (vASCommonFragment3 != null) {
            if (!o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (vASCommonFragment3.f197752e != 1) {
                a aVar = new a(vASCommonFragment3);
                if (vASCommonFragment3.isResumed()) {
                    aVar.run();
                } else {
                    m2.s(vASCommonFragment3.getF197751d(), "[onUserVisibleFocused] wait to fragment resume.", null);
                    vASCommonFragment3.f197758n.add(aVar);
                }
                vASCommonFragment3.f197752e = 1;
            }
        }
    }

    public abstract void Z6(boolean z16);

    public final void a7(boolean z16) throws JSONException {
        ss0 ss0Var;
        String string;
        String sessionBuffer;
        String string2;
        String string3;
        String str;
        String string4;
        String string5;
        m2.j("FinderHomeSlideProfileUI", "tryInitProfileFragment, directCreate: " + z16, null);
        FinderItem finderItem = this.f122080q;
        if (finderItem != null) {
            boolean z17 = finderItem.getBizInfo() != null;
            fz fzVar = jz.f126821y1;
            if (z17) {
                m2.j("FinderHomeSlideProfileUI", "getBizProfileFragment", null);
                mj bizInfo = finderItem.getBizInfo();
                if (bizInfo == null || (string = bizInfo.getString(0)) == null) {
                    string = "";
                }
                Intent intent = new Intent();
                AppCompatActivity context = getContext();
                o.f(context, "getContext(...)");
                fz.e(fzVar, context, intent, finderItem.getId(), null, 0, 1, false, 0, 192, null);
                intent.putExtra("Contact_User", string);
                intent.putExtra("Contact_Scene", 213);
                intent.putExtra("biz_profile_enter_from_finder", true);
                intent.putExtra("force_get_contact", true);
                intent.putExtra("key_use_new_contact_profile", true);
                intent.putExtra("finder_feed_id", finderItem.getId());
                intent.putExtra("biz_profile_tab_type", 1);
                String sessionBuffer2 = finderItem.getFeedObject().getSessionBuffer();
                if (sessionBuffer2 == null || sessionBuffer2.length() == 0) {
                    f3 f3Var = (f3) n0.c(f3.class);
                    long id6 = finderItem.getId();
                    AppCompatActivity context2 = getContext();
                    o.f(context2, "getContext(...)");
                    jz jzVarF = fzVar.f(context2);
                    sessionBuffer = f3Var.Md(id6, jzVarF != null ? jzVarF.f126830m : 0);
                } else {
                    sessionBuffer = finderItem.getFeedObject().getSessionBuffer();
                }
                intent.putExtra("Contact_Scene_Note", sessionBuffer);
                intent.putExtra("finder_from_feed_id", finderItem.getFeedObject().getId());
                AppCompatActivity context3 = getContext();
                o.f(context3, "getContext(...)");
                jz jzVarF2 = fzVar.f(context3);
                intent.putExtra("finder_from_feed_comment_scene", jzVarF2 != null ? jzVarF2.f126830m : 0);
                intent.putExtra("finder_from_feed_type", finderItem.isLiveFeed() ? 1 : 2);
                AppCompatActivity context4 = getContext();
                o.f(context4, "getContext(...)");
                jz jzVarF3 = fzVar.f(context4);
                al2 al2VarJ3 = jzVarF3 != null ? jzVarF3.J3() : null;
                boolean booleanExtra = getIntent().getBooleanExtra("is_from_ad", false);
                intent.putExtra("key_is_from_slide", true);
                if (booleanExtra) {
                    AppCompatActivity context5 = getContext();
                    o.f(context5, "getContext(...)");
                    jz jzVarF4 = fzVar.f(context5);
                    if (jzVarF4 != null && (str = jzVarF4.f126848w) != null) {
                        try {
                            String strOptString = new JSONObject(str).optString("sns_ad");
                            if (!x8.K0(strOptString)) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("adReportInfo", strOptString);
                                jSONObject.put("commentscene", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
                                if (al2VarJ3 == null || (string4 = al2VarJ3.getString(2)) == null) {
                                    string4 = "";
                                }
                                jSONObject.put("clicktabcontextid", string4);
                                jSONObject.put("findercontextid", (al2VarJ3 == null || (string5 = al2VarJ3.getString(1)) == null) ? "" : string5);
                                jSONObject.put("feedid", v.t(finderItem.getId()));
                                String string6 = jSONObject.toString();
                                o.f(string6, "toString(...)");
                                intent.putExtra("Contact_Finder_Buffer", i0.r(string6, ",", ";", false));
                            }
                        } catch (Exception unused) {
                            m2.e("FinderProfileUtils", "jumpBizProfile parse ad info", null);
                        }
                    }
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("commentscene", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
                    if (al2VarJ3 == null || (string2 = al2VarJ3.getString(2)) == null) {
                        string2 = "";
                    }
                    jSONObject2.put("clicktabcontextid", string2);
                    jSONObject2.put("findercontextid", (al2VarJ3 == null || (string3 = al2VarJ3.getString(1)) == null) ? "" : string3);
                    jSONObject2.put("feedid", v.t(finderItem.getId()));
                    String string7 = jSONObject2.toString();
                    o.f(string7, "toString(...)");
                    intent.putExtra("Contact_Finder_Buffer", i0.r(string7, ",", ";", false));
                }
                this.f122083t = V6(this, "com.tencent.mm.plugin.profile.ui.ContactInfoUI", intent, false, false, null, 28, null);
            } else {
                m2.j("FinderHomeSlideProfileUI", "getFinderProfileFragment", null);
                AppCompatActivity context6 = getContext();
                o.f(context6, "getContext(...)");
                jz jzVarF5 = fzVar.f(context6);
                int i16 = jzVarF5 != null ? jzVarF5.f126830m : 0;
                Intent intent2 = new Intent();
                AppCompatActivity context7 = getContext();
                MMActivity mMActivity = context7 instanceof MMActivity ? (MMActivity) context7 : null;
                if (mMActivity != null) {
                    intent2.putExtra("key_to_user_name", mMActivity.getIntent().getStringExtra("key_to_user_name"));
                    intent2.putExtra("from_user", mMActivity.getIntent().getStringExtra("from_user"));
                    intent2.putExtra("key_from_user_name", mMActivity.getIntent().getStringExtra("key_from_user_name"));
                    intent2.putExtra("report_scene", mMActivity.getIntent().getIntExtra("report_scene", 0));
                }
                intent2.putExtra("finder_username", finderItem.getUserName());
                intent2.putExtra("finder_read_feed_id", finderItem.getId());
                intent2.putExtra("finder_from_feed_id", finderItem.getId());
                intent2.putExtra("finder_from_feed_comment_scene", i16);
                intent2.putExtra("finder_from_feed_type", finderItem.isLiveFeed() ? 1 : 2);
                zd2 object_extend = finderItem.getFeedObject().getObject_extend();
                intent2.putExtra("key_finder_collection_id", (object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) ? null : Long.valueOf(ss0Var.getLong(0)));
                intent2.putExtra("key_is_from_slide", true);
                AppCompatActivity context8 = getContext();
                o.f(context8, "getContext(...)");
                fz.e(fzVar, context8, intent2, finderItem.getId(), null, 0, 1, false, 0, 192, null);
                AppCompatActivity context9 = getContext();
                o.f(context9, "getContext(...)");
                ((q9) ((s8) z.f207384a.a(context9).c(s8.class))).F3(finderItem.getId(), intent2);
                if (!(getContext() instanceof FinderShareFeedRelUI) && !(getContext() instanceof FinderShareFeedDetailUI) && !(getContext() instanceof FinderMsgFeedDetailUI)) {
                    intent2.putExtra("KEY_FROM_TIMELINE", true);
                }
                this.f122083t = V6(this, FinderProfileUI.class.getName(), intent2, false, false, null, 28, null);
            }
            VASCommonFragment vASCommonFragment = this.f122083t;
            if (vASCommonFragment != null) {
                if (z16 || this.f122082s == 1) {
                    i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
                    i2VarBeginTransaction.k(R.id.l8l, vASCommonFragment, null);
                    i2VarBeginTransaction.e();
                } else {
                    i2 i2VarBeginTransaction2 = getSupportFragmentManager().beginTransaction();
                    i2VarBeginTransaction2.k(R.id.l8l, vASCommonFragment, null);
                    i2VarBeginTransaction2.m(vASCommonFragment, n.CREATED);
                    i2VarBeginTransaction2.e();
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (W6()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        c cVarO0;
        super.onCreate(bundle);
        FinderPagerView finderPagerView = (FinderPagerView) findViewById(R.id.t99);
        if (finderPagerView == null) {
            return;
        }
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((g) ((oh5.n) a20.I9).getValue()).p()).booleanValue()) {
            finderPagerView.setOnPageScrollListener(new xl2.a(this));
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a(context).a(jz.class) : null;
            if (jzVar == null || (cVarO0 = k9.O0(jzVar, 0, 1, null)) == null) {
                return;
            }
            cVarO0.a(new xl2.c(this));
        }
    }
}
