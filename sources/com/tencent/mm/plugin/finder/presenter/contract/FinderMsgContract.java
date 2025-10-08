package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import ap.i;
import ap.m0;
import bv4.n0;
import c75.s;
import c75.s0;
import c75.w0;
import c75.y0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderMentionUpdateEvent;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderCommentResourceLoadingStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderMsgUIItemBrowseStruct;
import com.tencent.mm.feature.emoji.api.n6;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.feature.emoji.k0;
import com.tencent.mm.feature.emoji.q0;
import com.tencent.mm.modelbase.f;
import com.tencent.mm.plugin.appbrand.jsapi.contact.u0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.convert.cp;
import com.tencent.mm.plugin.finder.convert.ho;
import com.tencent.mm.plugin.finder.convert.io;
import com.tencent.mm.plugin.finder.convert.ko;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.mo;
import com.tencent.mm.plugin.finder.convert.no;
import com.tencent.mm.plugin.finder.convert.oo;
import com.tencent.mm.plugin.finder.convert.po;
import com.tencent.mm.plugin.finder.convert.qo;
import com.tencent.mm.plugin.finder.convert.tn;
import com.tencent.mm.plugin.finder.convert.uo;
import com.tencent.mm.plugin.finder.convert.vo;
import com.tencent.mm.plugin.finder.convert.wn;
import com.tencent.mm.plugin.finder.convert.wo;
import com.tencent.mm.plugin.finder.convert.xn;
import com.tencent.mm.plugin.finder.convert.xo;
import com.tencent.mm.plugin.finder.convert.zo;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.v40;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import com.tencent.mm.plugin.finder.view.UserRelationshipTagTextView;
import com.tencent.mm.plugin.finder.view.ar;
import com.tencent.mm.plugin.finder.view.emoji.FinderEmojiPickView;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.or;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.ui.tools.widget.n1;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.core.Database;
import d05.z;
import dl.kc;
import dl.ld;
import dl2.x;
import dl2.y;
import dz0.w6;
import e65.u;
import fk2.f3;
import fk2.p5;
import fk2.q2;
import g32.d4;
import g32.w3;
import gj2.a;
import gj2.c;
import gl.dd;
import ij0.e;
import iw1.f0;
import j42.k;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.x0;
import nt0.w1;
import o55.r;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.g;
import oh5.h;
import oh5.n;
import oq4.l;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c0;
import ph5.c1;
import pp2.c9;
import pp2.f5;
import pp2.w5;
import pp2.z8;
import q12.b;
import rg0.j1;
import s65.l1;
import sf2.e0;
import sf2.j3;
import sf2.l3;
import sf2.m3;
import sf2.n3;
import sf2.o3;
import sf2.q3;
import sf2.r3;
import sf2.s3;
import sf2.t3;
import sf2.v3;
import sf2.x3;
import sf2.y3;
import tw4.e1;
import tw4.t4;
import tw4.u7;
import us4.m;
import wk5.i0;
import wq4.a94;
import wq4.al2;
import wq4.b30;
import wq4.c30;
import wq4.d94;
import wq4.e30;
import wq4.ey0;
import wq4.f30;
import wq4.f72;
import wq4.hw3;
import wq4.i72;
import wq4.i86;
import wq4.j72;
import wq4.kr2;
import wq4.oc2;
import wq4.p82;
import wq4.rg2;
import wq4.rg5;
import wq4.rh4;
import wq4.sg5;
import wq4.v84;
import wq4.vh4;
import wq4.vv0;
import wq4.x72;
import wq4.z20;
import y42.l0;
import y42.t2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract;", "", "<init>", "()V", "MsgPresenter", "MsgViewCallback", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMsgContract {

    /* renamed from: a */
    public static final FinderMsgContract f115902a = new FinderMsgContract();

    /* renamed from: b */
    public static long f115903b = SystemClock.uptimeMillis();

    /* renamed from: c */
    public static final int f115904c = 20;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$MsgPresenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$MsgViewCallback;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class MsgPresenter implements a {

        /* renamed from: d */
        public final int f115905d;

        /* renamed from: e */
        public final int f115906e;

        /* renamed from: f */
        public final int[] f115907f;

        /* renamed from: g */
        public final String f115908g;

        /* renamed from: h */
        public MsgViewCallback f115909h;

        /* renamed from: i */
        public final ArrayList f115910i;

        /* renamed from: m */
        public long f115911m;

        /* renamed from: n */
        public final g f115912n;

        /* renamed from: o */
        public long f115913o;

        /* renamed from: p */
        public final FinderMsgUIItemBrowseStruct f115914p;

        /* renamed from: q */
        public final FinderMsgContract$MsgPresenter$msgUpdateListener$1 f115915q;

        /* renamed from: r */
        public final FinderMsgContract$MsgPresenter$thanksUpdateListener$1 f115916r;

        /* JADX WARN: Type inference failed for: r3v3, types: [com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgPresenter$msgUpdateListener$1] */
        /* JADX WARN: Type inference failed for: r3v4, types: [com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgPresenter$thanksUpdateListener$1] */
        public MsgPresenter(int i16, int i17, int[] msgTypes) {
            o.g(msgTypes, "msgTypes");
            this.f115905d = i16;
            this.f115906e = i17;
            this.f115907f = msgTypes;
            this.f115908g = "Finder.FinderFinderMsgContract.MsgPresenter." + hashCode();
            this.f115910i = new ArrayList();
            this.f115912n = h.a(new FinderMsgContract$MsgPresenter$finderUsername$2(this));
            this.f115914p = new FinderMsgUIItemBrowseStruct();
            final b0 b0Var = b0.f50648d;
            this.f115915q = new IListener<FinderMentionUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgPresenter$msgUpdateListener$1
                {
                    this.__eventId = -2136143875;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    FinderMentionUpdateEvent event = (FinderMentionUpdateEvent) iEvent;
                    o.g(event, "event");
                    kc kcVar = event.f51651g;
                    if (kcVar == null) {
                        return false;
                    }
                    long j16 = kcVar.f213407a;
                    v.V(new FinderMsgContract$MsgPresenter$msgUpdateListener$1$callback$1(this.f115927d, j16, j16, event));
                    return false;
                }
            };
            this.f115916r = new IListener<FinderThanksUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgPresenter$thanksUpdateListener$1
                {
                    this.__eventId = 1097932050;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    FinderThanksUpdateEvent event = (FinderThanksUpdateEvent) iEvent;
                    o.g(event, "event");
                    ld ldVar = event.f51678g;
                    String str = ldVar != null ? ldVar.f213501c : null;
                    v.V(new FinderMsgContract$MsgPresenter$thanksUpdateListener$1$callback$1(this.f115933d, ldVar != null ? Long.valueOf(ldVar.f213499a) : null, str, ldVar != null ? Integer.valueOf(ldVar.f213502d) : null, event));
                    return false;
                }
            };
        }

        public final void c() {
            MMActivity mMActivity;
            MsgViewCallback msgViewCallback = this.f115909h;
            x0 x0VarB = (msgViewCallback == null || (mMActivity = msgViewCallback.f115942g) == null) ? null : m.b(mMActivity);
            if (x0VarB == null) {
                m2.e(this.f115908g, "viewCallback?.getActivity()?.lifecycleScope is null", null);
            }
            bv4.m mVarC = n0.c(i.class);
            o.f(mVarC, "getService(...)");
            m0.e((i) mVarC, this.f115905d, this.f115906e, (String) ((n) this.f115912n).getValue(), null, new FinderMsgContract$MsgPresenter$doScene$1(x0VarB, this), new FinderMsgContract$MsgPresenter$doScene$2(this, x0VarB), 8, null);
            FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
            long jUptimeMillis = SystemClock.uptimeMillis();
            finderMsgContract.getClass();
            FinderMsgContract.f115903b = jUptimeMillis;
        }

        public final int e(long j16, int i16, boolean z16, boolean z17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            MsgViewCallback msgViewCallback = this.f115909h;
            if (msgViewCallback == null) {
                return -1;
            }
            ArrayList arrayList = new ArrayList();
            x xVar = y.f214881a;
            List listB = xVar.b(j16, i16, (32 & 4) != 0 ? new int[0] : this.f115907f, this.f115905d, (String) ((n) this.f115912n).getValue(), (32 & 32) != 0 ? 0 : 0);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                sf2.g gVarJ = xVar.j((dd) it.next());
                if (gVarJ != null) {
                    arrayList2.add(gVarJ);
                }
            }
            m2.j(this.f115908g, "loadMoreData mentionId:" + j16 + " limit:" + i16 + " list:" + arrayList2.size(), null);
            arrayList.addAll(arrayList2);
            if (this.f115905d == 1) {
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    dd ddVar = ((sf2.g) it5.next()).f355358d;
                    long j17 = ddVar.field_id;
                    long j18 = this.f115911m;
                    FinderMsgUIItemBrowseStruct finderMsgUIItemBrowseStruct = this.f115914p;
                    if (j17 < j18 || j18 == 0) {
                        int i17 = ddVar.field_type;
                        if (i17 == 1) {
                            finderMsgUIItemBrowseStruct.f54599m++;
                        } else if (i17 == 2) {
                            finderMsgUIItemBrowseStruct.f54600n++;
                        } else if (i17 == 3) {
                            finderMsgUIItemBrowseStruct.f54601o++;
                        } else if (i17 == 5) {
                            finderMsgUIItemBrowseStruct.f54602p++;
                        }
                        finderMsgUIItemBrowseStruct.f54594h++;
                    } else {
                        int i18 = ddVar.field_type;
                        if (i18 == 1) {
                            finderMsgUIItemBrowseStruct.f54595i++;
                        } else if (i18 == 2) {
                            finderMsgUIItemBrowseStruct.f54596j++;
                        } else if (i18 == 3) {
                            finderMsgUIItemBrowseStruct.f54597k++;
                        } else if (i18 == 5) {
                            finderMsgUIItemBrowseStruct.f54598l++;
                        }
                        finderMsgUIItemBrowseStruct.f54593g++;
                    }
                    finderMsgUIItemBrowseStruct.f54592f++;
                }
            }
            msgViewCallback.o(arrayList, z16, z17);
            return arrayList2.size();
        }

        public void f(MsgViewCallback callback) {
            o.g(callback, "callback");
            zo.x xVar = zo.y.f446449t;
            zo.y.f446450u.clear();
            alive();
            alive();
            this.f115909h = callback;
            m2.j(this.f115908g, "onAttach " + this.f115906e, null);
            if (this.f115905d == 1) {
                String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
                if (strYa == null) {
                    strYa = "";
                }
                FinderMsgUIItemBrowseStruct finderMsgUIItemBrowseStruct = this.f115914p;
                finderMsgUIItemBrowseStruct.f54590d = finderMsgUIItemBrowseStruct.b("SessionId", strYa, true);
            }
        }

        @Override // gj2.a
        public void onDetach() {
            dead();
            dead();
            if (this.f115905d == 1) {
                FinderMsgUIItemBrowseStruct finderMsgUIItemBrowseStruct = this.f115914p;
                finderMsgUIItemBrowseStruct.k();
                ((f3) n0.c(f3.class)).Dg(finderMsgUIItemBrowseStruct);
            }
            this.f115909h = null;
            m2.j(this.f115908g, "onDetach " + this.f115906e, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$MsgViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$MsgPresenter;", "Ls65/l1;", "UICallbackListener", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class MsgViewCallback implements c, l1 {

        /* renamed from: d */
        public final String f115939d;

        /* renamed from: e */
        public final int f115940e;

        /* renamed from: f */
        public final MsgPresenter f115941f;

        /* renamed from: g */
        public final MMActivity f115942g;

        /* renamed from: h */
        public final View f115943h;

        /* renamed from: i */
        public RecyclerView f115944i;

        /* renamed from: m */
        public RefreshLoadMoreLayout f115945m;

        /* renamed from: n */
        public MMProcessBar f115946n;

        /* renamed from: o */
        public r f115947o;

        /* renamed from: p */
        public TextView f115948p;

        /* renamed from: q */
        public WxRecyclerAdapter f115949q;

        /* renamed from: r */
        public w3 f115950r;

        /* renamed from: s */
        public final UICallbackListener f115951s;

        /* renamed from: t */
        public d4 f115952t;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001\u00a8\u0006\u0002\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$MsgViewCallback$UICallbackListener;", "", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
        public interface UICallbackListener {
            void s(dd ddVar);
        }

        public MsgViewCallback(MMActivity activity, View msgView, MsgPresenter presenter, UICallbackListener uICallbackListener) {
            o.g(activity, "activity");
            o.g(msgView, "msgView");
            o.g(presenter, "presenter");
            this.f115939d = "Finder.FinderMsgContract.MsgViewCallback." + hashCode();
            this.f115940e = 100;
            this.f115941f = presenter;
            this.f115942g = activity;
            this.f115943h = msgView;
            this.f115951s = uICallbackListener;
        }

        public static final void g(MsgViewCallback msgViewCallback, int i16) {
            MMActivity mMActivity = msgViewCallback.f115942g;
            switch (i16) {
                case -8003:
                    e1.i(mMActivity, R.string.f45, 0);
                    break;
                case -8002:
                    e1.i(mMActivity, R.string.cwu, 0);
                    break;
                case -8001:
                    e1.i(mMActivity, R.string.cv_, 0);
                    break;
            }
        }

        public static final void j(final MsgViewCallback msgViewCallback, final dd ddVar) {
            MsgPresenter msgPresenter = msgViewCallback.f115941f;
            final int i16 = msgPresenter.f115905d == 1 ? 7 : 5;
            long j16 = ddVar.field_objectId;
            String str = ddVar.field_objectNonceId;
            int i17 = msgPresenter.f115905d;
            MMActivity context = msgViewCallback.f115942g;
            o.g(context, "context");
            jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
            w3 w3Var = new w3(j16, str, i16, i17, "", true, null, null, 0L, null, false, false, null, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
            msgViewCallback.f115950r = w3Var;
            ma5.g gVarJ = w3Var.j();
            gVarJ.m(context);
            gVarJ.s(new a65.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$getCommentDetail$1
                /* JADX WARN: Removed duplicated region for block: B:41:0x011f  */
                /* JADX WARN: Removed duplicated region for block: B:44:0x0126  */
                /* JADX WARN: Removed duplicated region for block: B:52:0x0142  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x0190  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x01c3  */
                @Override // a65.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object call(java.lang.Object r35) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 525
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$getCommentDetail$1.call(java.lang.Object):java.lang.Object");
                }
            });
        }

        public static final void l(MsgViewCallback msgViewCallback, boolean z16, FinderObject finderObject, long j16) {
            String string;
            oh5.f0 f0Var;
            String string2;
            String string3;
            String string4;
            String string5;
            String string6;
            f72 mvInfo;
            i72 i72Var;
            f72 mvInfo2;
            i72 i72Var2;
            f72 mvInfo3;
            i72 i72Var3;
            f72 mvInfo4;
            i72 i72Var4;
            f72 mvInfo5;
            i72 i72Var5;
            f72 mvInfo6;
            i72 i72Var6;
            f72 mvInfo7;
            i72 i72Var7;
            f72 mvInfo8;
            i72 i72Var8;
            f72 mvInfo9;
            i72 i72Var9;
            f72 mvInfo10;
            i72 i72Var10;
            f72 mvInfo11;
            i72 i72Var11;
            f72 mvInfo12;
            i72 i72Var12;
            f72 mvInfo13;
            i72 i72Var13;
            f72 mvInfo14;
            i72 i72Var14;
            j72 j72Var;
            f72 mvInfo15;
            i72 i72Var15;
            f72 mvInfo16;
            i72 i72Var16;
            f72 mvInfo17;
            i72 i72Var17;
            FinderObjectDesc objectDesc;
            f72 mvInfo18;
            i72 i72Var18;
            LinkedList<FinderMedia> media;
            FinderMedia finderMedia;
            msgViewCallback.getClass();
            FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
            if (objectDesc2 == null || (media = objectDesc2.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) {
                string = null;
            } else {
                string = finderMedia.getThumbUrl() + finderMedia.getThumb_url_token();
            }
            if ((string == null || string.length() == 0) && (objectDesc = finderObject.getObjectDesc()) != null && (mvInfo18 = objectDesc.getMvInfo()) != null && (i72Var18 = (i72) mvInfo18.getCustom(1)) != null && (string = i72Var18.getString(8)) == null) {
                string = "";
            }
            FinderContact contact = finderObject.getContact();
            String nickname = contact != null ? contact.getNickname() : null;
            rh4 rh4Var = new rh4();
            long id6 = finderObject.getId();
            String objectNonceId = finderObject.getObjectNonceId();
            String str = msgViewCallback.f115939d;
            if (string == null || nickname == null || objectNonceId == null) {
                f0Var = null;
            } else {
                Intent intent = new Intent();
                intent.putExtra("key_mv_cover_url", string);
                intent.putExtra("key_mv_feed_id", v.t(id6));
                intent.putExtra("key_mv_nonce_id", objectNonceId);
                intent.putExtra("key_mv_poster", nickname);
                intent.putExtra("key_launch_mv_comment", z16);
                intent.putExtra("key_refer_mv_comment_id", j16);
                intent.putExtra("key_need_update_music_ball_url", true);
                FinderObjectDesc objectDesc3 = finderObject.getObjectDesc();
                if (objectDesc3 == null || (mvInfo17 = objectDesc3.getMvInfo()) == null || (i72Var17 = (i72) mvInfo17.getCustom(1)) == null || (string2 = i72Var17.getString(12)) == null) {
                    string2 = "";
                }
                intent.putExtra("key_mv_extra_info", string2);
                FinderObjectDesc objectDesc4 = finderObject.getObjectDesc();
                if (objectDesc4 == null || (mvInfo16 = objectDesc4.getMvInfo()) == null || (i72Var16 = (i72) mvInfo16.getCustom(1)) == null || (string3 = i72Var16.getString(13)) == null) {
                    string3 = "";
                }
                intent.putExtra("key_mv_identification", string3);
                FinderObjectDesc objectDesc5 = finderObject.getObjectDesc();
                intent.putExtra("key_mv_music_duration", (objectDesc5 == null || (mvInfo15 = objectDesc5.getMvInfo()) == null || (i72Var15 = (i72) mvInfo15.getCustom(1)) == null) ? 0 : i72Var15.getInteger(14));
                FinderObjectDesc objectDesc6 = finderObject.getObjectDesc();
                if (objectDesc6 == null || (mvInfo14 = objectDesc6.getMvInfo()) == null || (i72Var14 = (i72) mvInfo14.getCustom(1)) == null || (j72Var = (j72) i72Var14.getCustom(17)) == null || (string4 = j72Var.getString(0)) == null) {
                    string4 = "";
                }
                intent.putExtra("key_mv_music_operation_url", string4);
                FinderObjectDesc objectDesc7 = finderObject.getObjectDesc();
                if (objectDesc7 == null || (mvInfo13 = objectDesc7.getMvInfo()) == null || (i72Var13 = (i72) mvInfo13.getCustom(1)) == null || (string5 = i72Var13.getString(18)) == null) {
                    string5 = "";
                }
                intent.putExtra("key_mv_song_mid", string5);
                rh4Var.set(0, v.t(id6));
                rh4Var.set(1, objectNonceId);
                rh4Var.set(2, string);
                rh4Var.set(3, nickname);
                FinderObjectDesc objectDesc8 = finderObject.getObjectDesc();
                rh4Var.set(4, (objectDesc8 == null || (mvInfo12 = objectDesc8.getMvInfo()) == null || (i72Var12 = (i72) mvInfo12.getCustom(1)) == null) ? null : i72Var12.getString(1));
                FinderObjectDesc objectDesc9 = finderObject.getObjectDesc();
                rh4Var.set(5, (objectDesc9 == null || (mvInfo11 = objectDesc9.getMvInfo()) == null || (i72Var11 = (i72) mvInfo11.getCustom(1)) == null) ? null : i72Var11.getString(7));
                FinderObjectDesc objectDesc10 = finderObject.getObjectDesc();
                rh4Var.set(6, (objectDesc10 == null || (mvInfo10 = objectDesc10.getMvInfo()) == null || (i72Var10 = (i72) mvInfo10.getCustom(1)) == null) ? null : i72Var10.getString(12));
                FinderObjectDesc objectDesc11 = finderObject.getObjectDesc();
                rh4Var.set(7, (objectDesc11 == null || (mvInfo9 = objectDesc11.getMvInfo()) == null || (i72Var9 = (i72) mvInfo9.getCustom(1)) == null) ? null : i72Var9.getString(9));
                FinderObjectDesc objectDesc12 = finderObject.getObjectDesc();
                rh4Var.set(8, Long.valueOf((objectDesc12 == null || (mvInfo8 = objectDesc12.getMvInfo()) == null || (i72Var8 = (i72) mvInfo8.getCustom(1)) == null) ? 0L : i72Var8.getLong(11)));
                FinderObjectDesc objectDesc13 = finderObject.getObjectDesc();
                rh4Var.set(9, (objectDesc13 == null || (mvInfo7 = objectDesc13.getMvInfo()) == null || (i72Var7 = (i72) mvInfo7.getCustom(1)) == null) ? null : i72Var7.getString(1));
                FinderObjectDesc objectDesc14 = finderObject.getObjectDesc();
                rh4Var.set(10, Integer.valueOf((objectDesc14 == null || (mvInfo6 = objectDesc14.getMvInfo()) == null || (i72Var6 = (i72) mvInfo6.getCustom(1)) == null) ? 0 : i72Var6.getInteger(14)));
                FinderObjectDesc objectDesc15 = finderObject.getObjectDesc();
                rh4Var.set(14, (objectDesc15 == null || (mvInfo5 = objectDesc15.getMvInfo()) == null || (i72Var5 = (i72) mvInfo5.getCustom(1)) == null) ? null : i72Var5.getString(0));
                FinderObjectDesc objectDesc16 = finderObject.getObjectDesc();
                rh4Var.set(15, (objectDesc16 == null || (mvInfo4 = objectDesc16.getMvInfo()) == null || (i72Var4 = (i72) mvInfo4.getCustom(1)) == null) ? null : i72Var4.getString(6));
                FinderObjectDesc objectDesc17 = finderObject.getObjectDesc();
                rh4Var.set(16, (objectDesc17 == null || (mvInfo3 = objectDesc17.getMvInfo()) == null || (i72Var3 = (i72) mvInfo3.getCustom(1)) == null) ? null : i72Var3.getString(8));
                FinderObjectDesc objectDesc18 = finderObject.getObjectDesc();
                if (objectDesc18 == null || (mvInfo2 = objectDesc18.getMvInfo()) == null || (i72Var2 = (i72) mvInfo2.getCustom(1)) == null || (string6 = i72Var2.getString(18)) == null) {
                    string6 = "";
                }
                rh4Var.set(11, string6);
                rh4Var.set(13, string);
                m2.j(str, "jump to musicMvMainUI", null);
                FinderObjectDesc objectDesc19 = finderObject.getObjectDesc();
                if (objectDesc19 != null && (mvInfo = objectDesc19.getMvInfo()) != null && (i72Var = (i72) mvInfo.getCustom(1)) != null) {
                    v40.f120541a.e(i72Var, v.t(finderObject.getId()), 13, rh4Var);
                }
                vh4 vh4Var = new vh4();
                String string7 = UUID.randomUUID().toString();
                o.f(string7, "toString(...)");
                vh4Var.f412525e = string7;
                vh4Var.f412526f = 86;
                vh4Var.f412527g = v.t(finderObject.getId());
                vh4Var.f412524d = 5;
                MMActivity activity = msgViewCallback.f115942g;
                o.g(activity, "activity");
                vh4Var.f412529i = ((jz) z.f207384a.a(activity).a(jz.class)).f126832o;
                intent.putExtra("key_mv_report_data", vh4Var.toByteArray());
                String string8 = rh4Var.getString(14);
                if (string8 == null) {
                    string8 = "";
                }
                intent.putExtra("key_mv_song_name", string8);
                String string9 = rh4Var.getString(15);
                if (string9 == null) {
                    string9 = "";
                }
                intent.putExtra("key_mv_song_lyric", string9);
                String string10 = rh4Var.getString(4);
                if (string10 == null) {
                    string10 = "";
                }
                intent.putExtra("key_mv_singer_name", string10);
                String string11 = rh4Var.getString(5);
                if (string11 == null) {
                    string11 = "";
                }
                intent.putExtra("key_mv_album_name", string11);
                String string12 = rh4Var.getString(7);
                if (string12 == null) {
                    string12 = "";
                }
                intent.putExtra("key_mv_music_genre", string12);
                intent.putExtra("key_mv_issue_date", String.valueOf(rh4Var.getLong(8)));
                String string13 = rh4Var.getString(16);
                if (string13 == null) {
                    string13 = "";
                }
                intent.putExtra("key_mv_album_cover_url", string13);
                String string14 = rh4Var.getString(9);
                if (string14 == null) {
                    string14 = "";
                }
                intent.putExtra("key_mv_identification", string14);
                String string15 = rh4Var.getString(6);
                if (string15 == null) {
                    string15 = "";
                }
                intent.putExtra("key_mv_extra_info", string15);
                intent.putExtra("key_mv_music_duration", rh4Var.getInteger(10));
                intent.putExtra("key_mv_music_operation_url", rh4Var.getString(12));
                intent.putExtra("key_mv_song_mid", rh4Var.getString(11));
                ((j0) n0.c(j0.class)).Yf(activity, intent);
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                m2.j(str, "jump to musicMvMainUI error " + string + ' ' + nickname + ' ' + finderObject.getId() + ' ' + finderObject.getObjectNonceId(), null);
            }
        }

        @Override // s65.l1
        public boolean a(int i16, int i17, int i18, boolean z16, boolean z17) {
            m2.j(this.f115939d, "[onOverStart] dy=" + i17, null);
            MMProcessBar mMProcessBar = this.f115946n;
            if (mMProcessBar != null) {
                mMProcessBar.b(i17 / ((int) a3.f181960a.getResources().getDimension(R.dimen.cj)));
                return false;
            }
            o.o("rlProcessBar");
            throw null;
        }

        public final void b() {
            h42.n nVarM3;
            MMActivity context = this.f115942g;
            this.f115947o = new r(context);
            View view = this.f115943h;
            View viewFindViewById = view.findViewById(R.id.m6e);
            o.f(viewFindViewById, "findViewById(...)");
            RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById;
            this.f115945m = refreshLoadMoreLayout;
            refreshLoadMoreLayout.setLimitTopRequest(((int) a3.f181960a.getResources().getDimension(R.dimen.zi)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.bu)));
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f115945m;
            if (refreshLoadMoreLayout2 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setRefreshTargetY(((int) a3.f181960a.getResources().getDimension(R.dimen.dj)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.zi)));
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f115945m;
            if (refreshLoadMoreLayout3 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout3.setDamping(1.85f);
            View viewFindViewById2 = view.findViewById(R.id.m6l);
            o.f(viewFindViewById2, "findViewById(...)");
            this.f115946n = (MMProcessBar) viewFindViewById2;
            RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f115945m;
            if (refreshLoadMoreLayout4 == null) {
                o.o("rlLayout");
                throw null;
            }
            this.f115944i = refreshLoadMoreLayout4.getRecyclerView();
            View viewFindViewById3 = view.findViewById(R.id.ju1);
            o.f(viewFindViewById3, "findViewById(...)");
            this.f115948p = (TextView) viewFindViewById3;
            RecyclerView recyclerView = this.f115944i;
            if (recyclerView == null) {
                o.o("recyclerView");
                throw null;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            TextView textView = this.f115948p;
            if (textView == null) {
                o.o("refreshTip");
                throw null;
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$MsgViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    FinderMsgContract.MsgPresenter msgPresenter = this.f115964d.f115941f;
                    FinderMsgContract.MsgViewCallback msgViewCallback = msgPresenter.f115909h;
                    if (msgViewCallback != null) {
                        v.V(new FinderMsgContract$MsgViewCallback$showRefreshTip$1(null, msgViewCallback, false, 0));
                    }
                    FinderMsgContract.MsgViewCallback msgViewCallback2 = msgPresenter.f115909h;
                    if (msgViewCallback2 != null) {
                        RefreshLoadMoreLayout refreshLoadMoreLayout5 = msgViewCallback2.f115945m;
                        if (refreshLoadMoreLayout5 == null) {
                            o.o("rlLayout");
                            throw null;
                        }
                        refreshLoadMoreLayout5.L(false);
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$MsgViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            s sVar = new s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$initView$2
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    if (this.this$0.f115941f.f115905d != 2) {
                        if (type == x3.class.getName().hashCode()) {
                            return new xo(this.this$0.p());
                        }
                        if (type == t3.class.getName().hashCode()) {
                            return new qo(this.this$0.p());
                        }
                        if (type == j3.class.getName().hashCode()) {
                            return new tn(this.this$0.p());
                        }
                        if (type == y3.class.getName().hashCode()) {
                            return new zo();
                        }
                        if (type == m3.class.getName().hashCode()) {
                            return new io(this.this$0.p());
                        }
                        if (type == v3.class.getName().hashCode()) {
                            return new uo(this.this$0.p());
                        }
                        if (type == r3.class.getName().hashCode()) {
                            return new oo(this.this$0.p());
                        }
                        if (type == q3.class.getName().hashCode()) {
                            return new no(this.this$0.p());
                        }
                        if (type == sf2.w3.class.getName().hashCode()) {
                            return new wo();
                        }
                        if (type == n3.class.getName().hashCode()) {
                            return new ho(this.this$0.p());
                        }
                        k.a(this.this$0.f115939d, type);
                        return new l2();
                    }
                    if (type == x3.class.getName().hashCode()) {
                        return new xo(this.this$0.p());
                    }
                    if (type == t3.class.getName().hashCode()) {
                        return new qo(this.this$0.p());
                    }
                    if (type == j3.class.getName().hashCode()) {
                        return new wn(this.this$0.p(), null, null, 6, null);
                    }
                    if (type == y3.class.getName().hashCode()) {
                        return new zo();
                    }
                    if (type == m3.class.getName().hashCode()) {
                        return new mo(this.this$0.p());
                    }
                    if (type == v3.class.getName().hashCode()) {
                        return new vo(this.this$0.p());
                    }
                    if (type == r3.class.getName().hashCode()) {
                        return new oo(this.this$0.p());
                    }
                    if (type == q3.class.getName().hashCode()) {
                        return new no(this.this$0.p());
                    }
                    if (type == sf2.w3.class.getName().hashCode()) {
                        return new wo();
                    }
                    if (type == o3.class.getName().hashCode()) {
                        return new ko(this.this$0.p());
                    }
                    if (type == l3.class.getName().hashCode()) {
                        return new cp(this.this$0.p());
                    }
                    if (type == s3.class.getName().hashCode()) {
                        return new po(this.this$0.p());
                    }
                    k.a(this.this$0.f115939d, type);
                    return new l2();
                }
            };
            MsgPresenter msgPresenter = this.f115941f;
            ArrayList arrayList = msgPresenter.f115910i;
            if (msgPresenter.f115905d == 1 && msgPresenter.f115906e == 1) {
                dd ddVar = new dd();
                ddVar.field_id = Database.DictDefaultMatchValue;
                ddVar.field_createTime = Integer.MAX_VALUE;
                arrayList.add(0, new y3(ddVar));
            }
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(sVar, arrayList, true);
            this.f115949q = wxRecyclerAdapter;
            wxRecyclerAdapter.E = new y0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$initView$4
                @Override // c75.y0
                public void a(RecyclerView recyclerView2, w0 data) throws JSONException {
                    String string;
                    String string2;
                    o.g(recyclerView2, "recyclerView");
                    o.g(data, "data");
                    for (c75.x0 x0Var : data.f20470i) {
                        int iH = x0Var.f20472a.h();
                        int iHashCode = y3.class.getName().hashCode();
                        FinderMsgContract.MsgViewCallback msgViewCallback = this.f115965a;
                        if (iH == iHashCode) {
                            b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
                            int i16 = bVarV2 != null ? bVarV2.field_systemMsgCount : 0;
                            if (i16 > 0) {
                                bv4.m mVarC = n0.c(f3.class);
                                o.f(mVarC, "getService(...)");
                                f3 f3Var = (f3) mVarC;
                                MMActivity context2 = msgViewCallback.f115942g;
                                o.g(context2, "context");
                                jz jzVar = (jz) z.f207384a.a(context2).a(jz.class);
                                f3.ob(f3Var, "5", 4, 1, 5, 0, i16, null, null, 0L, jzVar != null ? jzVar.J3() : null, 0, 0, 3520, null);
                            }
                            ra raVarR = c9.r(((w6) n0.c(w6.class)).ke(), "NotificitionCenterNotify", np2.c.e(msgViewCallback.f115942g), false, false, 12, null);
                            z8 z8VarKe = ((w6) n0.c(w6.class)).ke();
                            MMActivity context3 = msgViewCallback.f115942g;
                            kr2 kr2VarB0 = z8VarKe.b0("NotificitionCenterNotify", np2.c.e(context3));
                            if (raVarR != null && kr2VarB0 != null) {
                                q2 q2Var = q2.f230565a;
                                o.g(context3, "context");
                                jz jzVar2 = (jz) z.f207384a.a(context3).a(jz.class);
                                q2.i(q2Var, "5", raVarR, kr2VarB0, 1, jzVar2 != null ? jzVar2.J3() : null, 0, null, 0, 0, 480, null);
                            }
                        }
                        c75.c cVar = x0Var.f20472a;
                        if (cVar.h() == x3.class.getName().hashCode() && (cVar instanceof x3)) {
                            dd ddVar2 = ((x3) cVar).f355358d;
                            if (ddVar2.field_notify != null) {
                                g0 g0Var = g0.INSTANCE;
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(ddVar2.field_notify.getInteger(2));
                                sb6.append(",1,");
                                sb6.append(v.t(ddVar2.field_id));
                                sb6.append(',');
                                sb6.append(np2.c.e(msgViewCallback.f115942g));
                                sb6.append(',');
                                oc2 oc2Var = ddVar2.field_notify;
                                String strR = "";
                                sb6.append((oc2Var == null || (string2 = oc2Var.getString(6)) == null) ? "" : i0.r(string2, ",", ";", false));
                                sb6.append(',');
                                oc2 oc2Var2 = ddVar2.field_notify;
                                if (oc2Var2 != null && (string = oc2Var2.getString(9)) != null) {
                                    strR = i0.r(string, ",", ";", false);
                                }
                                sb6.append(strR);
                                g0Var.kvStat(20849, sb6.toString());
                            }
                        }
                    }
                }
            };
            o.g(context, "context");
            jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
            if (jzVar != null && (nVarM3 = jzVar.M3(-1)) != null) {
                RecyclerView recyclerView2 = this.f115944i;
                if (recyclerView2 == null) {
                    o.o("recyclerView");
                    throw null;
                }
                nVarM3.d(recyclerView2);
            }
            RecyclerView recyclerView3 = this.f115944i;
            if (recyclerView3 == null) {
                o.o("recyclerView");
                throw null;
            }
            recyclerView3.setAdapter(this.f115949q);
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f115949q;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.f20416o = new c75.x() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$initView$5
                    @Override // c75.x
                    public void y1(c2 adapter, View view2, int i16, h3 h3Var) throws JSONException {
                        s0 holder = (s0) h3Var;
                        o.g(adapter, "adapter");
                        o.g(view2, "view");
                        o.g(holder, "holder");
                        int iX = i16 - ((c75.n0) adapter).X();
                        if (iX >= 0) {
                            final FinderMsgContract.MsgViewCallback msgViewCallback = this.f115966d;
                            if (iX < msgViewCallback.f115941f.f115910i.size()) {
                                FinderMsgContract.MsgPresenter msgPresenter2 = msgViewCallback.f115941f;
                                Object obj = msgPresenter2.f115910i.get(iX);
                                o.f(obj, "get(...)");
                                sf2.g gVar = (sf2.g) obj;
                                final dd ddVar2 = gVar.f355358d;
                                int i17 = ddVar2.field_businessType;
                                m2.j(msgViewCallback.f115939d, "onClick " + iX + " id:" + ddVar2.field_id + " commentId:" + ddVar2.field_commentId, null);
                                FinderMsgContract.MsgViewCallback.UICallbackListener uICallbackListener = msgViewCallback.f115951s;
                                if (uICallbackListener != null) {
                                    uICallbackListener.s(ddVar2);
                                }
                                int i18 = msgPresenter2.f115905d;
                                MMActivity context2 = msgViewCallback.f115942g;
                                if (i18 == 1 && msgPresenter2.f115906e == 1 && iX == 0) {
                                    b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
                                    int i19 = bVarV2 != null ? bVarV2.field_systemMsgCount : 0;
                                    ((f3) n0.c(f3.class)).gc(i19, 2L);
                                    ((j0) n0.c(j0.class)).Mb(context2, null, 1);
                                    if (i19 > 0) {
                                        bv4.m mVarC = n0.c(f3.class);
                                        o.f(mVarC, "getService(...)");
                                        f3 f3Var = (f3) mVarC;
                                        o.g(context2, "context");
                                        jz jzVar2 = (jz) z.f207384a.a(context2).a(jz.class);
                                        f3.ob(f3Var, "5", 4, 2, 5, 0, i19, null, null, 0L, jzVar2 != null ? jzVar2.J3() : null, 0, 0, 3520, null);
                                    }
                                    ra raVarR = c9.r(((w6) n0.c(w6.class)).ke(), "NotificitionCenterNotify", np2.c.e(context2), false, false, 12, null);
                                    kr2 kr2VarB0 = ((w6) n0.c(w6.class)).ke().b0("NotificitionCenterNotify", np2.c.e(context2));
                                    if (raVarR == null || kr2VarB0 == null) {
                                        return;
                                    }
                                    q2 q2Var = q2.f230565a;
                                    o.g(context2, "context");
                                    jz jzVar3 = (jz) z.f207384a.a(context2).a(jz.class);
                                    q2.i(q2Var, "5", raVarR, kr2VarB0, 2, jzVar3 != null ? jzVar3.J3() : null, 0, null, 0, 0, 480, null);
                                    ((w6) n0.c(w6.class)).ke().D("NotificitionCenterNotify", np2.c.e(context2));
                                    ((w6) n0.c(w6.class)).ke().D("AuthorProfileNotify", np2.c.e(context2));
                                    return;
                                }
                                int i26 = ddVar2.field_type;
                                if (i26 == 1) {
                                    FinderMsgContract.f115902a.n(context2, ddVar2, i18, true);
                                    return;
                                }
                                Context context3 = holder.f20431e;
                                if (i26 == 10 || i26 == 11) {
                                    if (i26 != 11 || x8.K0(ddVar2.field_username)) {
                                        return;
                                    }
                                    Intent intent = new Intent();
                                    intent.putExtra("finder_username", ddVar2.field_username);
                                    fz fzVar = jz.f126821y1;
                                    o.f(context3, "getContext(...)");
                                    fz.e(fzVar, context3, intent, 0L, null, 0, 9, false, 0, 192, null);
                                    ((j0) n0.c(j0.class)).pe(context3, intent);
                                    return;
                                }
                                if (i26 == 17) {
                                    Intent intent2 = new Intent();
                                    j0 j0Var = (j0) n0.c(j0.class);
                                    o.f(context3, "getContext(...)");
                                    j0Var.rf(context3, intent2);
                                    return;
                                }
                                dd ddVar3 = gVar.f355358d;
                                if (i26 == 2 && (ddVar2.field_extFlag & 16) > 0) {
                                    ((f3) n0.c(f3.class)).Rb(ddVar2.field_type, ddVar2.D0() ? 1 : 0, ddVar2.E0(), ddVar3.field_objectId);
                                    if (FinderMsgContract.f115902a.m(context2, ddVar2, msgPresenter2.f115905d)) {
                                        return;
                                    }
                                    d4 d4Var = msgViewCallback.f115952t;
                                    if (d4Var != null) {
                                        d4Var.e();
                                    }
                                    w3 w3Var = msgViewCallback.f115950r;
                                    if (w3Var != null) {
                                        w3Var.e();
                                    }
                                    long j16 = ddVar2.field_refVideoObjectId;
                                    String field_refVideoObjectNonceId = ddVar2.field_refVideoObjectNonceId;
                                    o.f(field_refVideoObjectNonceId, "field_refVideoObjectNonceId");
                                    o.g(context2, "context");
                                    jz jzVar4 = (jz) z.f207384a.a(context2).a(jz.class);
                                    d4 d4Var2 = new d4(j16, "", field_refVideoObjectNonceId, 0, jzVar4 != null ? jzVar4.J3() : null, 8, null);
                                    msgViewCallback.f115952t = d4Var2;
                                    ma5.g gVarJ = d4Var2.j();
                                    gVarJ.m(context2);
                                    gVarJ.s(new a65.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$checkMegaVideoDetail$1
                                        @Override // a65.a
                                        public Object call(Object obj2) {
                                            d94 d94Var;
                                            d94 d94Var2;
                                            f fVar = (f) obj2;
                                            final dd ddVar4 = ddVar2;
                                            final FinderMsgContract.MsgViewCallback msgViewCallback2 = msgViewCallback;
                                            if (fVar == null) {
                                                m2.j(msgViewCallback2.f115939d, "result == null id " + ddVar4.field_id + " content " + x8.G1(ddVar4.field_content), null);
                                            } else if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                                                String str = msgViewCallback2.f115939d;
                                                StringBuilder sb6 = new StringBuilder("get mega video detail success, id = ");
                                                d4 d4Var3 = msgViewCallback2.f115952t;
                                                sb6.append(d4Var3 != null ? Long.valueOf(d4Var3.f235422t) : null);
                                                m2.j(str, sb6.toString(), null);
                                                x72 x72Var = new x72();
                                                com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
                                                o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MegaVideoDetailResponse");
                                                x72Var.set(0, (v84) ((a94) fVar2).getCustom(1));
                                                com.tencent.mm.protobuf.f fVar3 = fVar.f66523d;
                                                o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MegaVideoDetailResponse");
                                                x72Var.set(1, (FinderContact) ((a94) fVar3).getCustom(2));
                                                FinderMsgContract.MsgPresenter msgPresenter3 = msgViewCallback2.f115941f;
                                                int i27 = msgPresenter3.f115905d == 1 ? 7 : 5;
                                                v84 v84Var = (v84) x72Var.getCustom(0);
                                                if (v84Var != null && (d94Var = (d94) v84Var.getCustom(18)) != null) {
                                                    long j17 = d94Var.getLong(0);
                                                    v84 v84Var2 = (v84) x72Var.getCustom(0);
                                                    String string = (v84Var2 == null || (d94Var2 = (d94) v84Var2.getCustom(18)) == null) ? null : d94Var2.getString(1);
                                                    int i28 = msgPresenter3.f115905d;
                                                    MMActivity context4 = msgViewCallback2.f115942g;
                                                    o.g(context4, "context");
                                                    jz jzVar5 = (jz) z.f207384a.a(context4).a(jz.class);
                                                    w3 w3Var2 = new w3(j17, string, i27, i28, "", true, null, null, 0L, null, false, false, null, jzVar5 != null ? jzVar5.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
                                                    msgViewCallback2.f115950r = w3Var2;
                                                    w3Var2.j().s(new a65.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$checkMegaVideoDetail$1$1$1
                                                        /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
                                                        @Override // a65.a
                                                        /*
                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                                                        */
                                                        public java.lang.Object call(java.lang.Object r21) throws org.json.JSONException {
                                                            /*
                                                                Method dump skipped, instructions count: 230
                                                                To view this dump change 'Code comments level' option to 'DEBUG'
                                                            */
                                                            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$checkMegaVideoDetail$1$1$1.call(java.lang.Object):java.lang.Object");
                                                        }
                                                    });
                                                }
                                            } else {
                                                FinderMsgContract.MsgViewCallback.g(msgViewCallback2, fVar.f66521b);
                                            }
                                            return oh5.f0.f319900a;
                                        }
                                    });
                                    return;
                                }
                                if (i26 != 4) {
                                    ((f3) n0.c(f3.class)).Rb(ddVar2.field_type, ddVar2.D0() ? 1 : 0, ddVar2.E0(), ddVar3.field_objectId);
                                    if (FinderMsgContract.f115902a.m(context2, ddVar2, msgPresenter2.f115905d)) {
                                        return;
                                    }
                                    w3 w3Var2 = msgViewCallback.f115950r;
                                    if (w3Var2 != null) {
                                        w3Var2.e();
                                    }
                                    FinderMsgContract.MsgViewCallback.j(msgViewCallback, ddVar2);
                                    return;
                                }
                                ((f3) n0.c(f3.class)).Rb(ddVar2.field_type, ddVar2.D0() ? 1 : 0, ddVar2.E0(), ddVar3.field_objectId);
                                oc2 oc2Var = ddVar2.field_notify;
                                if (oc2Var != null) {
                                    g0 g0Var = g0.INSTANCE;
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(ddVar2.field_notify.getInteger(2));
                                    sb6.append(",2,");
                                    sb6.append(v.t(ddVar2.field_id));
                                    sb6.append(',');
                                    sb6.append(np2.c.e(context2));
                                    sb6.append(',');
                                    String string = oc2Var.getString(6);
                                    sb6.append(string != null ? i0.r(string, ",", ";", false) : "");
                                    sb6.append(',');
                                    String string2 = oc2Var.getString(9);
                                    sb6.append(string2 != null ? i0.r(string2, ",", ";", false) : "");
                                    g0Var.kvStat(20849, sb6.toString());
                                    int integer = oc2Var.getInteger(2);
                                    if (integer == 1) {
                                        b5 b5Var = (b5) n0.c(b5.class);
                                        MMActivity mMActivity = msgViewCallback.f115942g;
                                        String string3 = oc2Var.getString(4);
                                        String string4 = oc2Var.getString(3);
                                        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
                                        appBrandStatObject.f82713f = u0.CTRL_INDEX;
                                        ((oc) b5Var).Fa(mMActivity, string3, "", 0, 0, string4, appBrandStatObject);
                                        return;
                                    }
                                    if (integer == 2) {
                                        Intent intent3 = new Intent();
                                        intent3.putExtra("rawUrl", oc2Var.getString(3));
                                        l.j(context2, "webview", ".ui.tools.WebViewUI", intent3, null);
                                        return;
                                    }
                                    if (integer == 3 || integer == 4) {
                                        w3 w3Var3 = msgViewCallback.f115950r;
                                        if (w3Var3 != null) {
                                            w3Var3.e();
                                        }
                                        FinderMsgContract.MsgViewCallback.j(msgViewCallback, ddVar2);
                                        return;
                                    }
                                    if (integer != 6) {
                                        if (integer != 8) {
                                            return;
                                        }
                                        w3 w3Var4 = msgViewCallback.f115950r;
                                        if (w3Var4 != null) {
                                            w3Var4.e();
                                        }
                                        FinderMsgContract.MsgViewCallback.j(msgViewCallback, ddVar2);
                                        return;
                                    }
                                    FinderJumpInfo finderJumpInfo = (FinderJumpInfo) oc2Var.getCustom(7);
                                    if (finderJumpInfo != null) {
                                        l0 l0Var = new l0(finderJumpInfo);
                                        t2 t2Var = t2.f429717a;
                                        o.f(context3, "getContext(...)");
                                        t2.g(t2Var, context3, l0Var, 6, null, 8, null);
                                        ((f3) n0.c(f3.class)).yg(context3, l0Var, ddVar2.field_id, true);
                                    }
                                }
                            }
                        }
                    }
                };
            }
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.f20415n = new c75.y() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$initView$6
                    @Override // c75.y
                    public boolean e(c2 adapter, final View view2, int i16, h3 h3Var) throws Resources.NotFoundException {
                        s0 holder = (s0) h3Var;
                        o.g(adapter, "adapter");
                        o.g(view2, "view");
                        o.g(holder, "holder");
                        final int iX = i16 - ((c75.n0) adapter).X();
                        if (iX < 0) {
                            return true;
                        }
                        final FinderMsgContract.MsgViewCallback msgViewCallback = this.f115967d;
                        if (iX >= msgViewCallback.f115941f.f115910i.size()) {
                            return true;
                        }
                        Object obj = msgViewCallback.f115941f.f115910i.get(iX);
                        o.f(obj, "get(...)");
                        StringBuilder sb6 = new StringBuilder("onLongClick ");
                        sb6.append(iX);
                        sb6.append(" id:");
                        final dd ddVar2 = ((sf2.g) obj).f355358d;
                        sb6.append(ddVar2.field_id);
                        sb6.append(" commentId:");
                        sb6.append(ddVar2.field_commentId);
                        m2.j(msgViewCallback.f115939d, sb6.toString(), null);
                        r rVar = msgViewCallback.f115947o;
                        if (rVar == null) {
                            o.o("popupMenu");
                            throw null;
                        }
                        rVar.a();
                        r rVar2 = msgViewCallback.f115947o;
                        if (rVar2 != null) {
                            rVar2.h(view2, new View.OnCreateContextMenuListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$onLongClick$1
                                @Override // android.view.View.OnCreateContextMenuListener
                                public final void onCreateContextMenu(ContextMenu contextMenu, View view3, ContextMenu.ContextMenuInfo contextMenuInfo) {
                                    contextMenu.add(0, msgViewCallback.f115940e, 0, view2.getResources().getString(R.string.ev_));
                                }
                            }, new t4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$onLongClick$2

                                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lwq4/vv0;", "it", "Loh5/f0;", "invoke", "(Lwq4/vv0;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$onLongClick$2$1, reason: invalid class name */
                                final class AnonymousClass1 extends q implements di5.l {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ qp2.f f115977d;

                                    /* renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ FinderMsgContract.MsgViewCallback f115978e;

                                    /* renamed from: f, reason: collision with root package name */
                                    public final /* synthetic */ dd f115979f;

                                    /* renamed from: g, reason: collision with root package name */
                                    public final /* synthetic */ int f115980g;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass1(qp2.f fVar, FinderMsgContract.MsgViewCallback msgViewCallback, dd ddVar, int i16) {
                                        super(1);
                                        this.f115977d = fVar;
                                        this.f115978e = msgViewCallback;
                                        this.f115979f = ddVar;
                                        this.f115980g = i16;
                                    }

                                    @Override // di5.l
                                    public Object invoke(Object obj) {
                                        vv0 it = (vv0) obj;
                                        o.g(it, "it");
                                        this.f115977d.b();
                                        FinderMsgContract.MsgViewCallback msgViewCallback = this.f115978e;
                                        String str = msgViewCallback.f115939d;
                                        StringBuilder sb6 = new StringBuilder("mentionId: ");
                                        dd ddVar = this.f115979f;
                                        sb6.append(ddVar.field_id);
                                        m2.j(str, sb6.toString(), null);
                                        x xVar = y.f214881a;
                                        FinderMsgContract.MsgPresenter msgPresenter = msgViewCallback.f115941f;
                                        xVar.a(ddVar, msgPresenter.f115905d);
                                        ArrayList arrayList = msgPresenter.f115910i;
                                        int i16 = this.f115980g;
                                        arrayList.remove(i16);
                                        WxRecyclerAdapter wxRecyclerAdapter = msgViewCallback.f115949q;
                                        if (wxRecyclerAdapter != null) {
                                            wxRecyclerAdapter.notifyItemRemoved(i16);
                                        }
                                        MMActivity mMActivity = msgViewCallback.f115942g;
                                        u7.makeText(mMActivity, mMActivity.getResources().getString(R.string.erj), 0).show();
                                        return oh5.f0.f319900a;
                                    }
                                }

                                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tencent/mm/modelbase/f;", "Lwq4/vv0;", "it", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/modelbase/f;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$onLongClick$2$2, reason: invalid class name */
                                final class AnonymousClass2 extends q implements di5.l {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ qp2.f f115981d;

                                    /* renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ FinderMsgContract.MsgViewCallback f115982e;

                                    /* renamed from: f, reason: collision with root package name */
                                    public final /* synthetic */ dd f115983f;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass2(qp2.f fVar, FinderMsgContract.MsgViewCallback msgViewCallback, dd ddVar) {
                                        super(1);
                                        this.f115981d = fVar;
                                        this.f115982e = msgViewCallback;
                                        this.f115983f = ddVar;
                                    }

                                    @Override // di5.l
                                    public Object invoke(Object obj) {
                                        this.f115981d.b();
                                        FinderMsgContract.MsgViewCallback msgViewCallback = this.f115982e;
                                        m2.j(msgViewCallback.f115939d, "del mention network error!: " + this.f115983f.field_id, null);
                                        MMActivity mMActivity = msgViewCallback.f115942g;
                                        u7.makeText(mMActivity, mMActivity.getResources().getString(R.string.eri), 0).show();
                                        return oh5.f0.f319900a;
                                    }
                                }

                                @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$onLongClick$2$3, reason: invalid class name */
                                final class AnonymousClass3 extends q implements di5.a {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ qp2.f f115984d;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass3(qp2.f fVar) {
                                        super(0);
                                        this.f115984d = fVar;
                                    }

                                    @Override // di5.a
                                    public Object invoke() {
                                        this.f115984d.b();
                                        return oh5.f0.f319900a;
                                    }
                                }

                                @Override // tw4.t4
                                public final void onMMMenuItemSelected(MenuItem menuItem, int i17) {
                                    int itemId = menuItem.getItemId();
                                    FinderMsgContract.MsgViewCallback msgViewCallback2 = msgViewCallback;
                                    if (itemId == msgViewCallback2.f115940e) {
                                        f3 f3Var = (f3) n0.c(f3.class);
                                        dd ddVar3 = ddVar2;
                                        f3Var.cb(0, 1, ddVar3.field_type);
                                        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(zo.x.e(zo.y.f446449t, 2, 0, np2.c.e(msgViewCallback2.f115942g), false, 8, null));
                                        qp2.c cVar = qp2.f.f338740d;
                                        MMActivity mMActivity = msgViewCallback2.f115942g;
                                        qp2.f fVarA = qp2.c.a(cVar, mMActivity, mMActivity.getResources().getString(R.string.f9y), 200L, null, 8, null);
                                        fVarA.a();
                                        bv4.m mVarC = n0.c(i.class);
                                        o.f(mVarC, "getService(...)");
                                        m0.d((i) mVarC, "", ddVar3.field_id, null, ddVar3.field_objectId, ddVar3.field_commentId, gVarB, ddVar3.field_type, ddVar3.field_svrMentionId, new AnonymousClass1(fVarA, msgViewCallback2, ddVar3, iX), new AnonymousClass2(fVarA, msgViewCallback2, ddVar3), new AnonymousClass3(fVarA));
                                    }
                                }
                            }, TouchableLayout.f200170d, TouchableLayout.f200171e);
                            return true;
                        }
                        o.o("popupMenu");
                        throw null;
                    }
                };
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout5 = this.f115945m;
            if (refreshLoadMoreLayout5 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout5.setOverCallback(this);
            RefreshLoadMoreLayout refreshLoadMoreLayout6 = this.f115945m;
            if (refreshLoadMoreLayout6 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout6.setActionCallback(new s65.o3() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$initView$7
                @Override // s65.o3
                public void b(int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    boolean zB = zo.y.f446449t.b();
                    FinderMsgContract.MsgViewCallback msgViewCallback = this.f115968a;
                    if (zB) {
                        msgViewCallback.f115941f.c();
                        return;
                    }
                    FinderMsgContract.MsgPresenter msgPresenter2 = msgViewCallback.f115941f;
                    long j16 = ((sf2.g) ph5.n0.g0(msgPresenter2.f115910i)).f355358d.field_id;
                    FinderMsgContract.f115902a.getClass();
                    msgPresenter2.e(j16, FinderMsgContract.f115904c, true, false);
                }

                @Override // s65.o3
                public void c(s65.q3 reason) {
                    o.g(reason, "reason");
                }

                @Override // s65.o3
                public void d(int i16, l75.a aVar, boolean z16) {
                    FinderMsgContract.MsgViewCallback msgViewCallback = this.f115968a;
                    msgViewCallback.f115941f.c();
                    RecyclerView recyclerView4 = msgViewCallback.f115944i;
                    if (recyclerView4 != null) {
                        recyclerView4.setItemAnimator(new pn2.l0());
                    } else {
                        o.o("recyclerView");
                        throw null;
                    }
                }

                @Override // s65.o3
                public void e(s65.q3 reason) {
                    o.g(reason, "reason");
                    final FinderMsgContract.MsgViewCallback msgViewCallback = this.f115968a;
                    RefreshLoadMoreLayout refreshLoadMoreLayout7 = msgViewCallback.f115945m;
                    if (refreshLoadMoreLayout7 == null) {
                        o.o("rlLayout");
                        throw null;
                    }
                    RefreshLoadMoreLayout.u(refreshLoadMoreLayout7, null, 1, null);
                    RecyclerView recyclerView4 = msgViewCallback.f115944i;
                    if (recyclerView4 != null) {
                        recyclerView4.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgViewCallback$initView$7$onRefreshEnd$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView recyclerView5 = msgViewCallback.f115944i;
                                if (recyclerView5 != null) {
                                    recyclerView5.setItemAnimator(new androidx.recyclerview.widget.z());
                                } else {
                                    o.o("recyclerView");
                                    throw null;
                                }
                            }
                        }, 1000L);
                    } else {
                        o.o("recyclerView");
                        throw null;
                    }
                }
            });
            if (!zo.y.f446449t.b()) {
                Pattern pattern = v.f3296a;
                v.I(u.d(), new FinderMsgContract$MsgViewCallback$initView$8(this));
            }
            v.T(300L, new FinderMsgContract$MsgViewCallback$initView$9(this));
        }

        @Override // s65.l1
        public void e(int i16) {
            m2.j(this.f115939d, "[onOverStop]", null);
            MMProcessBar mMProcessBar = this.f115946n;
            if (mMProcessBar != null) {
                mMProcessBar.d();
            } else {
                o.o("rlProcessBar");
                throw null;
            }
        }

        @Override // s65.l1
        public boolean f(int i16, int i17, int i18, boolean z16, boolean z17) {
            m2.j(this.f115939d, "[onOverEnd] dy=" + i17, null);
            return false;
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f115942g;
        }

        public final void o(List msgList, boolean z16, boolean z17) {
            o.g(msgList, "msgList");
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            f0Var.f292775d = this.f115941f.f115910i.size();
            long jLongValue = 0;
            if (z16) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                FinderMsgContract.f115902a.getClass();
                long j16 = jUptimeMillis - FinderMsgContract.f115903b;
                a20 a20Var = a20.f118939a;
                if (j16 < ((Number) a20Var.a1().p()).longValue()) {
                    jLongValue = ((Number) a20Var.a1().p()).longValue() - j16;
                }
            }
            v.T(jLongValue, new FinderMsgContract$MsgViewCallback$finishLoadMore$1(this, msgList, z17, f0Var));
        }

        public final xn p() {
            MsgPresenter msgPresenter = this.f115941f;
            return new xn(msgPresenter.f115905d, msgPresenter.f115906e);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[gm2.i.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gm2.i iVar = gm2.i.f254570d;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                gm2.i iVar2 = gm2.i.f254570d;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                gm2.i iVar3 = gm2.i.f254570d;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                gm2.i iVar4 = gm2.i.f254570d;
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private FinderMsgContract() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x00b6 A[PHI: r15
  0x00b6: PHI (r15v3 java.lang.String) = (r15v2 java.lang.String), (r15v13 java.lang.String) binds: [B:311:0x00b1, B:308:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0145  */
    /* JADX WARN: Type inference failed for: r15v8, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String j(com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract r18, android.content.Context r19, int r20, boolean r21, java.lang.String r22, gl.dd r23, boolean r24, boolean r25, boolean r26, boolean r27, int r28, java.lang.Object r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract.j(com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract, android.content.Context, int, boolean, java.lang.String, gl.dd, boolean, boolean, boolean, boolean, int, java.lang.Object):java.lang.String");
    }

    public static void p(FinderMsgContract finderMsgContract, final View redPacketBanner, final i86 i86Var, String viewId, String str, Integer num, di5.a aVar, int i16, Object obj) {
        final String str2 = (i16 & 8) != 0 ? null : str;
        final Integer num2 = (i16 & 16) != 0 ? null : num;
        final di5.a aVar2 = (i16 & 32) != 0 ? null : aVar;
        finderMsgContract.getClass();
        o.g(redPacketBanner, "redPacketBanner");
        o.g(viewId, "viewId");
        if (i86Var == null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(redPacketBanner, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract", "refreshRedPackBanner", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/ThankRedPackageInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            redPacketBanner.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(redPacketBanner, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract", "refreshRedPackBanner", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/ThankRedPackageInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        String string = i86Var.getString(1);
        if (string == null) {
            string = "";
        }
        TextView textView = (TextView) redPacketBanner.findViewById(R.id.t4h);
        textView.setText(((jk2.m0) ((w5) n0.c(w5.class))).Ra(string, (int) textView.getTextSize(), false));
        int integer = i86Var.getInteger(0);
        if (integer == 0) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(redPacketBanner, arrayList2.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract", "refreshRedPackBanner", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/ThankRedPackageInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            redPacketBanner.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(redPacketBanner, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract", "refreshRedPackBanner", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/ThankRedPackageInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (integer == 1) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(redPacketBanner, arrayList3.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract", "refreshRedPackBanner", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/ThankRedPackageInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            redPacketBanner.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(redPacketBanner, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract", "refreshRedPackBanner", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/ThankRedPackageInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            redPacketBanner.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$refreshRedPackBanner$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(view);
                    Object[] array = arrayList4.toArray();
                    arrayList4.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$refreshRedPackBanner$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    t2 t2Var = t2.f429717a;
                    Context context = view.getContext();
                    o.f(context, "getContext(...)");
                    FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                    finderJumpInfo.setHtml5_info((Html5Info) i86Var.getCustom(3));
                    t2Var.G(context, new l0(finderJumpInfo), null);
                    di5.a aVar3 = aVar2;
                    if (aVar3 != null) {
                        aVar3.invoke();
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$refreshRedPackBanner$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        } else if (integer == 2 || integer == 3) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(redPacketBanner, arrayList4.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract", "refreshRedPackBanner", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/ThankRedPackageInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            redPacketBanner.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(redPacketBanner, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract", "refreshRedPackBanner", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/ThankRedPackageInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            redPacketBanner.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$refreshRedPackBanner$1$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(view);
                    Object[] array = arrayList5.toArray();
                    arrayList5.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$refreshRedPackBanner$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    t2 t2Var = t2.f429717a;
                    Context context = view.getContext();
                    o.f(context, "getContext(...)");
                    FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                    finderJumpInfo.setMini_app_info((MiniAppInfo) i86Var.getCustom(2));
                    l0 l0Var = new l0(finderJumpInfo);
                    l0Var.f429623m = new j11.w0();
                    t2.L(t2Var, context, l0Var, 0, false, null, 0.0f, 60, null);
                    di5.a aVar3 = aVar2;
                    if (aVar3 != null) {
                        aVar3.invoke();
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$refreshRedPackBanner$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
        kq1.a aVar3 = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
        aVar3.pe(redPacketBanner, viewId);
        aVar3.ae(redPacketBanner, 8, 29309);
        aVar3.da(redPacketBanner, new tq1.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$refreshRedPackBanner$1$3$1
            @Override // tq1.a
            public final Map b(String str3) {
                Context context = redPacketBanner.getContext();
                o.f(context, "getContext(...)");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                oh5.l[] lVarArr = new oh5.l[6];
                lVarArr[0] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
                lVarArr[1] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
                lVarArr[2] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
                i86 i86Var2 = i86Var;
                lVarArr[3] = new oh5.l("red_envelope_banner_type", i86Var2 != null ? Integer.valueOf(i86Var2.getInteger(0)) : null);
                lVarArr[4] = new oh5.l("feed_id", str2);
                lVarArr[5] = new oh5.l("like_panel", num2);
                return c1.j(lVarArr);
            }
        });
        aVar3.xd(redPacketBanner, 40, 1, false);
    }

    public final void a(Context context, int i16) {
        rg5 rg5Var;
        Object next;
        o.g(context, "context");
        String strV = j1.u().d().v(y2.USERINFO_MENTION_LIST_INTERACTION_JUMP_STRING_SYNC, "");
        o.d(strV);
        if (strV.length() > 0) {
            sg5 sg5Var = new sg5();
            try {
                sg5Var.parseFrom(x8.h(strV));
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
            LinkedList list = sg5Var.getList(0);
            o.f(list, "getReward_tips_infos(...)");
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((rg5) next).getList(0).contains(Integer.valueOf(i16))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            rg5Var = (rg5) next;
            m2.j("FinderMsgContract", "trigger_type: " + i16 + ", listSize: " + sg5Var.getList(0).size(), null);
            LinkedList list2 = sg5Var.getList(0);
            o.f(list2, "getReward_tips_infos(...)");
            int i17 = 0;
            for (Object obj : list2) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                rg5 rg5Var2 = (rg5) obj;
                m2.j("FinderMsgContract", "read RewardTipsInfo, index: " + i17 + ", triggerType: " + rg5Var2.getList(0) + ", jumpType: " + rg5Var2.getInteger(1) + ", showType: " + rg5Var2.getInteger(2) + ", link: " + rg5Var2.getString(3) + ", expireTime: " + rg5Var2.getLong(4), null);
                i17 = i18;
            }
            sg5Var.getList(0).remove(rg5Var);
            try {
                j1.u().d().x(y2.USERINFO_MENTION_LIST_INTERACTION_JUMP_STRING_SYNC, x8.l(sg5Var.toByteArray()));
            } catch (Exception unused) {
            }
            StringBuilder sb6 = new StringBuilder("getFinderMentionListInteractionInfo, url: ");
            sb6.append(rg5Var != null ? rg5Var.getString(3) : null);
            sb6.append(", showType: ");
            sb6.append(rg5Var != null ? Integer.valueOf(rg5Var.getInteger(2)) : null);
            sb6.append(", jumpType: ");
            sb6.append(rg5Var != null ? Integer.valueOf(rg5Var.getInteger(1)) : null);
            m2.j("FinderMsgContract", sb6.toString(), null);
        } else {
            rg5Var = null;
        }
        if (rg5Var == null) {
            return;
        }
        if (rg5Var.getLong(4) < nt0.kc.e()) {
            m2.j("FinderMsgContract", "info invaild", null);
            return;
        }
        if (rg5Var.getInteger(1) == 1) {
            if (rg5Var.getInteger(2) == 1) {
                String string = rg5Var.getString(3);
                l(context, string != null ? string : "", true);
            } else {
                String string2 = rg5Var.getString(3);
                l(context, string2 != null ? string2 : "", false);
            }
        }
    }

    public final void b(final s0 holder, long j16, long j17, int i16, z20 z20Var, boolean z16) {
        LinkedList list;
        o.g(holder, "holder");
        b30 b30Var = (z20Var == null || (list = z20Var.getList(0)) == null) ? null : (b30) ph5.n0.X(list);
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.smp);
        if (viewGroup == null) {
            return;
        }
        if (z16 || i16 != 1 || b30Var == null) {
            viewGroup.setVisibility(8);
            return;
        }
        final FinderEmojiView finderEmojiView = (FinderEmojiView) holder.n(R.id.smm);
        finderEmojiView.setEmojiMaxSize(holder.f20431e.getResources().getDimensionPixelSize(R.dimen.dn));
        finderEmojiView.setEmojiMinSize(finderEmojiView.getEmojiMaxSize() / 2);
        final h0 h0Var = new h0();
        n6 n6Var = (n6) n0.c(n6.class);
        String string = b30Var.getString(0);
        if (string == null) {
            string = "";
        }
        h0Var.f292782d = ((com.tencent.mm.feature.emoji.l2) n6Var).fa(string, b30Var.getByteString(5));
        viewGroup.setVisibility(0);
        if (((Boolean) a20.f118939a.B().p()).booleanValue()) {
            String md52 = ((IEmojiInfo) h0Var.f292782d).getMd5();
            o.f(md52, "getMd5(...)");
            if (!i0.w(md52, "failedTest", false)) {
                h0Var.f292782d = ((com.tencent.mm.feature.emoji.l2) ((n6) n0.c(n6.class))).fa("failedTest:" + ((IEmojiInfo) h0Var.f292782d).getMd5(), null);
            }
        }
        IEmojiInfo emojiInfo = finderEmojiView.getEmojiInfo();
        if (!o.b(emojiInfo != null ? emojiInfo.getMd5() : null, ((IEmojiInfo) h0Var.f292782d).getMd5())) {
            finderEmojiView.setEmojiInfo((IEmojiInfo) h0Var.f292782d);
            finderEmojiView.requestLayout();
        }
        final ViewGroup viewGroup2 = (ViewGroup) holder.n(R.id.smq);
        final View viewN = holder.n(R.id.ddp);
        final View viewN2 = holder.n(R.id.stb);
        final View viewN3 = holder.n(R.id.stc);
        finderEmojiView.setDownloadListener(new FinderMsgContract$convertCommentEmoji$1(j17, j16, i16, h0Var));
        finderEmojiView.setStatusListener(new mq.b() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$convertCommentEmoji$2
            @Override // mq.b
            public void a(int i17) {
                boolean zH0 = ((IEmojiInfo) h0Var.f292782d).H0();
                ViewGroup viewGroup3 = viewGroup2;
                if (zH0 || i17 == 1) {
                    viewGroup3.setVisibility(8);
                    return;
                }
                if (i17 == 0) {
                    viewGroup3.setVisibility(0);
                    View view = viewN;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view2 = viewN2;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view3 = viewN3;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                if (i17 == -1) {
                    viewGroup3.setVisibility(0);
                    View view4 = viewN;
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view5 = viewN2;
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view6 = viewN3;
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(0);
                    Collections.reverse(arrayList6);
                    ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        });
        if (((Boolean) ((o32.g) ((n) a20.f119324za).getValue()).p()).booleanValue()) {
            finderEmojiView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$convertCommentEmoji$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    Object[] objArr = new Object[2];
                    h0 h0Var2 = h0Var;
                    String md53 = ((IEmojiInfo) h0Var2.f292782d).getMd5();
                    if (md53 == null) {
                        md53 = "";
                    }
                    objArr[0] = md53;
                    FinderEmojiView finderEmojiView2 = finderEmojiView;
                    objArr[1] = Integer.valueOf(finderEmojiView2.getStatus());
                    m2.j("FinderMsgContract", "emoji longClick: %s status:%d", objArr);
                    if (finderEmojiView2.getStatus() == -1) {
                        finderEmojiView2.getDelegate().reload();
                    } else if (!x8.K0(((IEmojiInfo) h0Var2.f292782d).getMd5())) {
                        v5 v5Var = (v5) n0.c(v5.class);
                        String md54 = ((IEmojiInfo) h0Var2.f292782d).getMd5();
                        if (md54 == null) {
                            md54 = "";
                        }
                        if (((k0) v5Var).fa(md54) == null) {
                            n6 n6Var2 = (n6) n0.c(n6.class);
                            String md55 = ((IEmojiInfo) h0Var2.f292782d).getMd5();
                            if (md55 == null) {
                                md55 = "";
                            }
                            ((com.tencent.mm.feature.emoji.l2) n6Var2).aa(md55, (IEmojiInfo) h0Var2.f292782d);
                            ((q0) ((z5) n0.c(z5.class))).ya((IEmojiInfo) h0Var2.f292782d);
                        }
                        String md56 = ((IEmojiInfo) h0Var2.f292782d).getMd5();
                        vj.u uVar = new vj.u(md56 != null ? md56 : "", (IEmojiInfo) h0Var2.f292782d);
                        uVar.f383170a = 41;
                        p6 p6Var = (p6) n0.c(p6.class);
                        if (p6Var != null) {
                            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(holder.f20431e, uVar);
                        }
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentEmoji$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
    }

    public final void c(final s0 holder, final long j16, final long j17, final int i16, z20 z20Var, boolean z16) throws Resources.NotFoundException {
        String str;
        LinkedList list;
        o.g(holder, "holder");
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.smt);
        final e30 e30Var = (z20Var == null || (list = z20Var.getList(1)) == null) ? null : (e30) ph5.n0.X(list);
        if (z16 || i16 != 2 || e30Var == null) {
            viewGroup.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        final ImageView imageView = (ImageView) holder.n(R.id.c7_);
        int dimensionPixelSize = holder.f20431e.getResources().getDimensionPixelSize(R.dimen.dn);
        int iMin = Math.min(e30Var.getInteger(2), e30Var.getInteger(3));
        float fMax = iMin == 0 ? 1.0f : Math.max(e30Var.getInteger(2), e30Var.getInteger(3)) / iMin;
        if (fMax > 1.3333334f) {
            fMax = 1.3333334f;
        }
        if (e30Var.getInteger(3) > e30Var.getInteger(2)) {
            viewGroup.getLayoutParams().width = dimensionPixelSize;
            viewGroup.getLayoutParams().height = (int) (dimensionPixelSize * fMax);
        } else {
            viewGroup.getLayoutParams().width = (int) (dimensionPixelSize * fMax);
            viewGroup.getLayoutParams().height = dimensionPixelSize;
        }
        final h0 h0Var = new h0();
        final kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        g0Var.f292780d = 1L;
        String string = e30Var.getString(7);
        str = "";
        if (string == null || string.length() == 0) {
            h0Var.f292782d = e30Var.getString(0);
            String string2 = e30Var.getString(1);
            str = string2 != null ? string2 : "";
            g0Var.f292780d = 0L;
        } else {
            h0Var.f292782d = e30Var.getString(7);
            String string3 = e30Var.getString(8);
            if (string3 != null) {
                str = string3;
            }
        }
        final String str2 = str;
        if (((Boolean) a20.f118939a.B().p()).booleanValue()) {
            h0Var.f292782d = "failedTest:" + ((String) h0Var.f292782d);
        }
        final ViewGroup viewGroup2 = (ViewGroup) holder.n(R.id.smu);
        final View viewN = holder.n(R.id.t_7);
        final View viewN2 = holder.n(R.id.t9u);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        m1 m1Var = new m1((e) ((n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue());
        ((f5) n0.c(f5.class)).getClass();
        gj0.c cVarA = m1Var.a(new z3(((String) h0Var.f292782d) + str2, f40.f119622f));
        oj0.e eVar = new oj0.e() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$convertCommentImage$1
            @Override // oj0.e
            public void a(sj0.a aVar, mj0.n nVar, Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                StringBuilder sb6 = new StringBuilder("imageLoader: result:");
                sb6.append(bitmap != null);
                m2.j("FinderMsgContract", sb6.toString(), null);
                boolean z17 = bitmap != null;
                FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
                v.V(new FinderMsgContract$convertCommentImage$showImageStatus$1(z17, viewGroup2, viewN2, viewN));
            }
        };
        cVarA.getClass();
        cVarA.f247285d = eVar;
        cVarA.f247291j = new oj0.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$convertCommentImage$2
            @Override // oj0.a
            public final void a(boolean z17, Object[] objArr) {
                m2.j("FinderMsgContract", "imageLoader: download:" + z17, null);
                FinderCommentResourceLoadingStruct finderCommentResourceLoadingStruct = new FinderCommentResourceLoadingStruct();
                finderCommentResourceLoadingStruct.q(v.t(j17));
                finderCommentResourceLoadingStruct.p(v.t(j16));
                finderCommentResourceLoadingStruct.f53840f = i16;
                finderCommentResourceLoadingStruct.f53841g = !z17 ? 1L : 0L;
                finderCommentResourceLoadingStruct.f53842h = System.currentTimeMillis() - jCurrentTimeMillis;
                finderCommentResourceLoadingStruct.f53843i = finderCommentResourceLoadingStruct.b("Url", (String) h0Var.f292782d, true);
                finderCommentResourceLoadingStruct.f53846l = finderCommentResourceLoadingStruct.b("Token", str2, true);
                finderCommentResourceLoadingStruct.f53844j = g0Var.f292780d;
                finderCommentResourceLoadingStruct.k();
                g0.INSTANCE.idkeyStat(2091L, z17 ? 2L : 3L, 1L, false);
                FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
                v.V(new FinderMsgContract$convertCommentImage$showImageStatus$1(z17, viewGroup2, viewN2, viewN));
            }
        };
        cVarA.f247290i = new oj0.b(viewGroup2, viewN2, viewN) { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$convertCommentImage$3

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f116014a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f116015b;

            {
                this.f116014a = viewN2;
                this.f116015b = viewN;
            }
        };
        o.d(imageView);
        cVarA.b(imageView, true);
        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$convertCommentImage$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentImage$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                Intent intent = new Intent();
                e30 e30Var2 = e30Var;
                String string4 = e30Var2.getString(0);
                String string5 = e30Var2.getString(1);
                if (string5 == null) {
                    string5 = "";
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(e30Var2.getString(7));
                String string6 = e30Var2.getString(8);
                sb6.append(string6 != null ? string6 : "");
                String string7 = sb6.toString();
                a20 a20Var = a20.f118939a;
                if (((Boolean) ((q32.a) ((n) a20.Ea).getValue()).p()).booleanValue()) {
                    string4 = Uri.parse(e30Var2.getString(0)).buildUpon().clearQuery().toString() + "-failedTest";
                }
                intent.putExtra("nowUrl", string4 + string5);
                intent.putExtra("thumbUrl", string7);
                intent.putExtra("urlList", new String[]{string4 + string5});
                intent.putExtra("ShowIndicator", false);
                intent.putExtra("BottomSheetStyle", 0);
                intent.putExtra("FinderScene", 1);
                intent.putExtra("FinderCommentId", j16);
                intent.putExtra("FinderFeedId", j17);
                intent.putExtra("FinderRawUrl", string4);
                intent.putExtra("FinderUrlToken", string5);
                s0 s0Var = holder;
                Context context = s0Var.f20431e;
                o.f(context, "getContext(...)");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                intent.putExtra("key_ref_comment_scene", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
                intent.putExtra("key_click_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
                intent.putExtra("key_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
                Rect rect = new Rect();
                imageView.getGlobalVisibleRect(rect);
                m2.j("FinderMsgContract", "doPreviewImg left %d, top %d, w %d, h %d", Integer.valueOf(rect.top), Integer.valueOf(rect.top), Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
                intent.putExtra("img_gallery_width", rect.width()).putExtra("img_gallery_height", rect.height()).putExtra("img_gallery_left", rect.left).putExtra("img_gallery_top", rect.top);
                int iWidth = rect.width();
                Context context2 = s0Var.f20431e;
                if (iWidth > 0 && rect.height() > 0 && rect.height() < is4.a.k(context2)) {
                    intent.putExtra("shouldRunDragAnimation", true);
                }
                l.j(context2, "subapp", ".ui.gallery.GestureGalleryUI", intent, null);
                ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentImage$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
    }

    public final String d(FinderCommentFooter finderCommentFooter, int i16, e0 e0Var, int i17, IEmojiInfo iEmojiInfo, f30 f30Var) {
        String pickEmojiStr;
        int size;
        LinkedList list;
        Object next;
        FinderEmojiPickView quickPickEmoji;
        pickEmojiStr = "0";
        if (finderCommentFooter != null && (quickPickEmoji = finderCommentFooter.getQuickPickEmoji()) != null) {
            pickEmojiStr = quickPickEmoji.getPickEmojiStr().length() > 0 ? quickPickEmoji.getPickEmojiStr() : "0";
            quickPickEmoji.setPickEmojiStr("");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("CandidateEmoji", pickEmojiStr);
        jSONObject.put("comment_source", finderCommentFooter != null ? finderCommentFooter.getCommentSource() : 1);
        jSONObject.put("Entertype", ((f3) n0.c(f3.class)).Ce(i16));
        if (e0Var != null) {
            jSONObject.put("click_choose_finder_cnt", e0Var.f355318a);
            jSONObject.put("input_finder_cnt", e0Var.f355319b);
            jSONObject.put("remind_finder_list", e0Var.f355320c);
        }
        FinderMsgContract finderMsgContract = f115902a;
        finderMsgContract.getClass();
        if (f30Var == null || (list = f30Var.getList(0)) == null) {
            size = 0;
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (o.b(((c30) next).getString(0), w1.s())) {
                    break;
                }
            }
            size = next == null ? list.size() : list.size() - 1;
        }
        jSONObject.put("friend_recommend_cnt", size);
        finderMsgContract.getClass();
        jSONObject.put("ContentType", i17);
        JSONObject jSONObject2 = new JSONObject();
        if (iEmojiInfo != null) {
            jSONObject2.put("pid", iEmojiInfo.getGroupId());
            jSONObject2.put("emoticon_designerid", iEmojiInfo.j1());
            jSONObject2.put("emoticon_activityid", iEmojiInfo.Q());
        }
        jSONObject.put("big_sticker_info", jSONObject2);
        String md52 = iEmojiInfo != null ? iEmojiInfo.getMd5() : null;
        jSONObject.put("EmoticonMd5", md52 != null ? md52 : "");
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final void e(final MMActivity context, final dd mention, final int i16) {
        o.g(context, "context");
        o.g(mention, "mention");
        final int i17 = i16 == 1 ? 7 : 5;
        long j16 = mention.field_objectId;
        String str = mention.field_objectNonceId;
        jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
        ma5.g gVarJ = new w3(j16, str, i17, i16, "", true, null, null, 0L, null, false, false, null, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null).j();
        gVarJ.m(context);
        gVarJ.s(new a65.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$getCommentDetail$1
            /* JADX WARN: Removed duplicated region for block: B:53:0x0161  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0193  */
            @Override // a65.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object call(java.lang.Object r37) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 473
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$getCommentDetail$1.call(java.lang.Object):java.lang.Object");
            }
        });
    }

    public final int f(dd mention) {
        o.g(mention, "mention");
        return k(mention.field_contact) ? 1 : 2;
    }

    public final int g(Context context, int i16) {
        if (i16 == 1) {
            o.g(context, "context");
            z zVar = z.f207384a;
            if (context instanceof AppCompatActivity) {
                return ((or) zVar.a((AppCompatActivity) context).a(or.class)).L3();
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        o.g(context, "context");
        z zVar2 = z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((lp2.e) zVar2.a((AppCompatActivity) context).a(lp2.e.class)).L3();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final String h(int i16) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("comment_source", i16);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final al2 i(Context context, int i16) {
        jz jzVar;
        o.g(context, "context");
        if (context instanceof MMFragmentActivity) {
            jzVar = (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar == null) {
            return null;
        }
        al2 al2VarJ3 = jzVar.J3();
        al2VarJ3.set(5, Integer.valueOf(i16));
        return al2VarJ3;
    }

    public final boolean k(FinderContact finderContact) {
        String username;
        return (finderContact == null || (username = finderContact.getUsername()) == null || !i0.l(username, "@finder", false)) ? false : true;
    }

    public final void l(Context context, String str, boolean z16) {
        if (z16) {
            bv4.m mVarC = n0.c(yb0.q2.class);
            o.f(mVarC, "getService(...)");
            ((com.tencent.mm.plugin.webview.ui.tools.widget.m1) yb0.q2.Sc((yb0.q2) mVarC, context, str, null, new n1(0.0f, 0.0f, null, false, false, 1, false, false, 0, false, false, 0, false, false, false, null, false, 0, false, 2, false, 1572559, null), 4, null)).show();
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }

    public final boolean m(Context context, dd mention, int i16) throws JSONException {
        o.g(context, "context");
        o.g(mention, "mention");
        if (mention.field_objectType != 6) {
            return false;
        }
        String str = mention.field_memberProviderFinderusername;
        if (str == null || str.length() == 0) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                u7.makeText(context, "no providerUsername", 1).show();
            }
            m2.j("FinderMsgContract", "no providerUsername", null);
        } else {
            Intent intent = new Intent();
            intent.putExtra("key_member_top_feed", mention.field_objectId);
            intent.putExtra("key_member_inlet_source", 26);
            intent.putExtra("feed_object_id", mention.field_objectId);
            intent.putExtra("mention_id", mention.field_id);
            intent.putExtra("mention_create_time", mention.field_createTime);
            intent.putExtra("from_scene", i16);
            s(intent, mention);
            jz.f126821y1.c(context, intent);
            if (((Number) a20.f118939a.Y().p()).intValue() == 1) {
                hw3 hw3Var = mention.field_likeInfo;
                if ((hw3Var != null ? hw3Var.getInteger(2) : 0) > 0) {
                    intent.putExtra("key_show_first_like_tag", true);
                }
            }
            j0 j0Var = (j0) n0.c(j0.class);
            String field_memberProviderFinderusername = mention.field_memberProviderFinderusername;
            o.f(field_memberProviderFinderusername, "field_memberProviderFinderusername");
            j0Var.Sf(context, intent, field_memberProviderFinderusername, 0, 0);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:226:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x02f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(final android.content.Context r22, gl.dd r23, int r24, boolean r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract.n(android.content.Context, gl.dd, int, boolean):void");
    }

    public final int o(dd mention, int i16) {
        String string;
        rg2 rg2Var;
        if (i16 != 1) {
            if (i16 != 2) {
                return 0;
            }
            if ((mention.D0() || (mention.field_extFlag & 1) == 0) ? false : true) {
                return 2;
            }
            return (mention.y0() && b32.g.h(b32.h.f11556a, mention.field_username, null, false, false, 14, null)) ? 1 : 0;
        }
        o.g(mention, "mention");
        int i17 = mention.field_type;
        boolean z16 = i17 == 1 || i17 == 10 || i17 == 11;
        boolean z17 = i17 == 17;
        ey0 ey0Var = mention.field_followReason;
        boolean z18 = (ey0Var == null || ey0Var.getInteger(0) == 0) ? false : true;
        p82 p82Var = mention.field_svrMention;
        if (p82Var == null || (rg2Var = (rg2) p82Var.getCustom(53)) == null || (string = rg2Var.getString(0)) == null) {
            string = "";
        }
        if ((mention.D0() || (mention.field_extFlag & 1) == 0) ? false : true) {
            return 6;
        }
        if ((mention.field_extFlag & 64) > 0) {
            return 1;
        }
        if (z16 && z18) {
            return 3;
        }
        if (string.length() > 0) {
            return 7;
        }
        if (!z16 && !z17 && mention.field_followFlag == 1) {
            return 2;
        }
        if (mention.field_orderCount > 0) {
            return 4;
        }
        return mention.field_interactionCount > 0 ? 5 : 0;
    }

    public final void q(View view, dd ddVar, int i16, int i17, boolean z16) {
        int i18 = z16 ? 16 : i16 == 1 ? 14 : 15;
        int i19 = ddVar.y0() ? 1 : 2;
        bv4.m mVarC = n0.c(f3.class);
        o.f(mVarC, "getService(...)");
        f3 f3Var = (f3) mVarC;
        Context context = view.getContext();
        o.f(context, "getContext(...)");
        long j16 = i18;
        Context context2 = view.getContext();
        o.f(context2, "getContext(...)");
        FinderContact finderContact = ddVar.field_contact;
        f3.Mc(f3Var, context, j16, 1L, false, i19, i17, j(this, context2, i16, false, finderContact != null ? finderContact.getUsername() : null, ddVar, z16, false, true, false, com.tencent.mm.plugin.appbrand.jsapi.p3.CTRL_INDEX, null), 8, null);
    }

    public final void r(Context context, int i16) throws JSONException {
        o.g(context, "context");
        al2 al2VarI = i(context, 97);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 6);
        } catch (JSONException unused) {
        }
        p5.e(p5.f230556a, al2VarI, "", i16, jSONObject, false, 16, null);
    }

    public final void s(Intent intent, dd mention) {
        o.g(intent, "<this>");
        o.g(mention, "mention");
        intent.putExtra("mention_finder", mention.field_svrMention.toByteArray());
    }

    public final void t(View view, final sf2.g msg, final int i16, final boolean z16, final boolean z17, final boolean z18) {
        o.g(msg, "msg");
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$setClickListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws JSONException {
                    boolean z19;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$setClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
                        z19 = false;
                    } else {
                        m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
                        z19 = true;
                    }
                    q52.i.f333220a = jCurrentTimeMillis;
                    if (z19) {
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$setClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    }
                    dd ddVar = msg.f355358d;
                    Context context = view2.getContext();
                    o.f(context, "getContext(...)");
                    this.n(context, ddVar, i16, z17);
                    FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
                    Context context2 = view2.getContext();
                    o.f(context2, "getContext(...)");
                    finderMsgContract.getClass();
                    p5.e(p5.f230556a, finderMsgContract.i(context2, 117), "protrait", 1, null, false, 24, null);
                    if (z16) {
                        this.q(view2, ddVar, i16, 1, z18);
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$setClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
    }

    public final void u(UserRelationshipTagTextView view, final dd mention, final int i16) {
        rg2 rg2Var;
        String string;
        o.g(view, "view");
        o.g(mention, "mention");
        int iO = o(mention, i16);
        if (i16 == 1) {
            view.setVisibility(0);
            String string2 = "";
            switch (iO) {
                case 1:
                    view.a(ar.f123832d, null);
                    break;
                case 2:
                    view.a(ar.f123833e, null);
                    break;
                case 3:
                    int integer = mention.field_followReason.getInteger(0);
                    if (integer == 1) {
                        string2 = view.getResources().getString(R.string.cxx);
                    } else if (integer == 2) {
                        string2 = view.getResources().getString(R.string.cxv);
                    } else if (integer == 3) {
                        string2 = view.getResources().getString(R.string.cxw);
                    }
                    o.d(string2);
                    view.a(ar.f123835g, string2);
                    break;
                case 4:
                    view.g(mention.field_orderCount);
                    break;
                case 5:
                    view.f(mention.field_interactionCount);
                    break;
                case 6:
                    view.a(ar.f123836h, null);
                    break;
                case 7:
                    p82 p82Var = mention.field_svrMention;
                    if (p82Var != null && (rg2Var = (rg2) p82Var.getCustom(53)) != null && (string = rg2Var.getString(0)) != null) {
                        string2 = string;
                    }
                    view.a(ar.f123837i, string2);
                    break;
                default:
                    view.setVisibility(8);
                    break;
            }
        } else if (i16 == 2) {
            view.setVisibility(0);
            if (iO == 1) {
                view.a(ar.f123834f, null);
            } else if (iO != 2) {
                view.setVisibility(8);
            } else {
                view.a(ar.f123836h, null);
            }
        }
        if (view.getVisibility() == 0) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((n) a20.Q9).getValue()).p()).intValue() == 1) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$setMentionUserTag$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) throws JSONException {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view2);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$setMentionUserTag$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        if (view2 == null) {
                            ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$setMentionUserTag$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                            return;
                        }
                        Context context = view2.getContext();
                        o.f(context, "getContext(...)");
                        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
                        this.f116047d.n(context, mention, i16, true);
                        dd ddVar = mention;
                        this.f116047d.q(view2, ddVar, i16, 7, ddVar.field_type == 17);
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$setMentionUserTag$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(android.content.Intent r2, int r3, int r4) {
        /*
            r1 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.o.g(r2, r0)
            r0 = 1
            if (r3 != r0) goto L13
            if (r4 == 0) goto L10
            if (r4 == r0) goto Ld
            goto L17
        Ld:
            r3 = 35
            goto L1e
        L10:
            r3 = 37
            goto L1e
        L13:
            if (r4 == 0) goto L1c
            if (r4 == r0) goto L19
        L17:
            r3 = 0
            goto L1e
        L19:
            r3 = 34
            goto L1e
        L1c:
            r3 = 36
        L1e:
            java.lang.String r4 = "key_enter_profile_type"
            r2.putExtra(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract.v(android.content.Intent, int, int):void");
    }

    public final void w(Context context) {
        Resources resources = context.getResources();
        String string = resources != null ? resources.getString(R.string.epi) : null;
        if (string == null || string.length() == 0) {
            return;
        }
        u7.makeText(context, string, 0).show();
    }

    public final dd x(MMActivity mMActivity, int i16) {
        o.g(mMActivity, "<this>");
        if (!mMActivity.getIntent().hasExtra("mention_finder")) {
            return null;
        }
        p82 p82Var = new p82();
        byte[] byteArrayExtra = mMActivity.getIntent().getByteArrayExtra("mention_finder");
        if (byteArrayExtra != null) {
            try {
                p82Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        return y.f214881a.k(i16, p82Var, "");
    }
}
