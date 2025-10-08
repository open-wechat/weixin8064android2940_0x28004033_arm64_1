package com.tencent.mm.plugin.finder.feed;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.cd2;
import wq4.jp1;
import wq4.kw5;
import wq4.mx3;
import wq4.yw4;
import wq4.zg0;

/* loaded from: classes2.dex */
public final class cm extends j1 {
    public View A;
    public int B;
    public yw4 C;

    /* renamed from: v */
    public View f100629v;

    /* renamed from: w */
    public int f100630w;

    /* renamed from: x */
    public float f100631x;

    /* renamed from: y */
    public float f100632y;

    /* renamed from: z */
    public String f100633z;

    /* JADX WARN: Illegal instructions before constructor call */
    public cm(MMActivity context, int i16, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        z16 = (i18 & 8) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, i16, i17, z16, 0, false, 48, null);
        this.f100633z = "";
    }

    public static /* synthetic */ void R(cm cmVar, TextView textView, String str, Integer num, di5.a aVar, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            num = null;
        }
        if ((i16 & 8) != 0) {
            aVar = null;
        }
        cmVar.Q(textView, str, num, aVar);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        q22.e eVar;
        String str5;
        fk2.i0 i0Var;
        Class cls;
        String str6;
        String str7;
        q22.e eVar2;
        byte[] byteArray;
        FinderItem feedObject;
        FinderItem feedObject2;
        String nickName;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0 || iX >= u().f103191e.getSize()) {
            return;
        }
        sf2.j5 j5Var = (sf2.j5) u().f103191e.getDataListJustForAdapter().get(iX);
        if (j5Var instanceof BaseFinderFeed) {
            StringBuilder sb6 = new StringBuilder("onGridItemClick ");
            sb6.append(iX);
            sb6.append(" id:");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            sb6.append(baseFinderFeed.getFeedObject().getId());
            sb6.append(", pos:");
            sb6.append(iX);
            sb6.append(", nonceId:");
            sb6.append(baseFinderFeed.getFeedObject().getObjectNonceId());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiFeedUIContract.PoiFeedViewCallback", sb6.toString(), null);
            boolean zC = md2.j4.f304079a.C(baseFinderFeed);
            fk2.i0 i0Var2 = fk2.i0.f230361a;
            int i17 = this.f101161f;
            MMActivity context = this.f101159d;
            str = "";
            if (zC) {
                if (com.tencent.mm.sdk.platformtools.x8.D0(baseFinderFeed.getFeedObject().getUserName(), np2.c.e(context))) {
                    bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    dz0.na naVar = (dz0.na) mVarC;
                    MMActivity mMActivity = this.f101159d;
                    long id6 = baseFinderFeed.getFeedObject().getId();
                    String objectNonceId = baseFinderFeed.getFeedObject().getObjectNonceId();
                    jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
                    if (liveInfo == null) {
                        liveInfo = new jp1();
                    }
                    dz0.na.n4(naVar, mMActivity, id6, objectNonceId, liveInfo, null, null, null, null, baseFinderFeed.c0(), null, null, 1776, null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(j5Var);
                    Intent intent = new Intent();
                    oh5.l lVarDa = ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).da(arrayList, j5Var);
                    List list = (List) lVarDa.f319907d;
                    int iIntValue = ((Number) lVarDa.f319908e).intValue();
                    zg0 zg0Var = new zg0();
                    zg0Var.set(0, "");
                    zg0Var.set(1, "");
                    zg0Var.set(2, Boolean.FALSE);
                    zg0Var.set(3, -1);
                    zg0Var.set(4, -1);
                    zg0Var.set(5, 1);
                    mx3 mx3Var = new mx3();
                    mx3Var.set(1, Integer.valueOf(i17));
                    boolean z16 = j5Var instanceof BaseFinderFeed;
                    BaseFinderFeed baseFinderFeed2 = z16 ? (BaseFinderFeed) j5Var : null;
                    if (baseFinderFeed2 != null && (feedObject2 = baseFinderFeed2.getFeedObject()) != null && (nickName = feedObject2.getNickName()) != null) {
                        str = nickName;
                    }
                    mx3Var.set(2, str);
                    BaseFinderFeed baseFinderFeed3 = z16 ? (BaseFinderFeed) j5Var : null;
                    mx3Var.set(5, (baseFinderFeed3 == null || (feedObject = baseFinderFeed3.getFeedObject()) == null) ? null : feedObject.getFeedObject());
                    zg0Var.set(6, mx3Var);
                    ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(this.f101159d, intent, list, iIntValue, zg0Var, null);
                }
                al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                fk2.f3.vb((fk2.f3) mVarC2, al2VarJ3, j5Var.getItemId(), this.f101166n.getRecyclerView(), 0, null, 0L, null, 120, null);
                i0Var2.b(al2VarJ3, j5Var, 18);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiFeedUIContract.PoiFeedViewCallback", "onGridItemClick return for live feed, commentScene:" + i17, null);
                return;
            }
            fk2.s5 s5VarCa = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Ca(j5Var.getItemId(), 96);
            q22.e eVar3 = q22.e.f332550a;
            if (s5VarCa != null) {
                try {
                    str2 = "getService(...)";
                    try {
                        JSONObject jSONObjectB = eVar3.b(this.C, this.B, "poitab");
                        cd2 cd2Var = s5VarCa.f230623a;
                        g32.i4 i4Var = g32.i4.f235504a;
                        String string = cd2Var.getString(5);
                        if (string == null) {
                            string = "";
                        }
                        String string2 = jSONObjectB.toString();
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        cd2Var.set(5, g32.i4.l(i4Var, string, string2, false, 4, null));
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                }
            } else {
                str2 = "getService(...)";
            }
            Intent intent2 = new Intent();
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((oh5.n) a20.G3).getValue()).p()).booleanValue()) {
                BaseFeedLoader baseFeedLoader = u().f103191e;
                FinderPoiFeedLoader finderPoiFeedLoader = baseFeedLoader instanceof FinderPoiFeedLoader ? (FinderPoiFeedLoader) baseFeedLoader : null;
                if (finderPoiFeedLoader != null) {
                    kw5 kw5Var = finderPoiFeedLoader.f101673e;
                    if (kw5Var != null) {
                        byteArray = kw5Var.toByteArray();
                        eVar2 = eVar3;
                    } else {
                        eVar2 = eVar3;
                        byteArray = null;
                    }
                    intent2.putExtra("key_location", byteArray);
                    intent2.putExtra("key_from_type", finderPoiFeedLoader.f101674f);
                    intent2.putExtra("key_from_scene", finderPoiFeedLoader.f101675g);
                    intent2.putExtra("key_tab_id", finderPoiFeedLoader.f101677i);
                    String stringExtra = intent2.getStringExtra("key_extra_info");
                    str = stringExtra != null ? stringExtra : "";
                    JSONObject jSONObject = str.length() > 0 ? new JSONObject(str) : new JSONObject();
                    jSONObject.put("ref_commentscene", i17);
                    String string3 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string3, "toString(...)");
                    intent2.putExtra("key_extra_info", wk5.i0.r(string3, ",", ";", false));
                } else {
                    eVar2 = eVar3;
                }
                str3 = "toString(...)";
                eVar = eVar2;
                BaseFeedLoader.saveCache$default(u().f103191e, intent2, iX, null, 4, null);
                str4 = "poitab";
                str5 = ";";
                str6 = str2;
                i0Var = i0Var2;
                cls = com.tencent.mm.plugin.finder.viewmodel.component.jz.class;
                str7 = ",";
                z22.x.e(intent2, view, 0L, false, false, z22.u.ya(z22.u.f441242d, getRecyclerView(), ((BaseFinderFeed) j5Var).getFeedObject().getId(), u().f103191e.getDataListJustForAdapter(), null, 8, null), 14, null);
                if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ef()) {
                    i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
                    MMActivity mMActivity2 = this.f101159d;
                    wl wlVar = new wl(this, intent2);
                    ((h90.z0) u0Var).getClass();
                    yp3.k0.h(mMActivity2, 34359738368L, null, wlVar, 3);
                } else {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).yg(context, intent2);
                }
            } else {
                str3 = "toString(...)";
                str4 = "poitab";
                eVar = eVar3;
                str5 = ";";
                i0Var = i0Var2;
                cls = com.tencent.mm.plugin.finder.viewmodel.component.jz.class;
                str6 = str2;
                str7 = ",";
                BaseFinderFeed baseFinderFeed4 = (BaseFinderFeed) j5Var;
                intent2.putExtra("FEED_ID", baseFinderFeed4.getFeedObject().getId());
                intent2.putExtra("FEED_NONCE_ID", baseFinderFeed4.getFeedObject().getObjectNonceId());
                intent2.putExtra("TITLE_WORDING", "");
                intent2.putExtra("GET_REL_SCENE", 17);
                intent2.putExtra("POI_LATITUDE", this.f100631x);
                intent2.putExtra("POI_LONGITUDE", this.f100632y);
                z22.x.e(intent2, view, 0L, false, false, z22.u.ya(z22.u.f441242d, getRecyclerView(), baseFinderFeed4.getFeedObject().getId(), u().f103191e.getDataListJustForAdapter(), null, 8, null), 14, null);
                BaseFeedLoader.saveCacheToIntent$default(u().f103191e, intent2, ph5.b0.c(j5Var), u().f103191e.getLastBuffer(), 0, null, 16, null);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Pa(context, intent2);
            }
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(context).a(cls);
            if (jzVar != null) {
                al2 al2VarJ32 = jzVar.J3();
                JSONObject jSONObjectB2 = eVar.b(this.C, this.B, str4);
                bv4.m mVarC3 = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC3, str6);
                long id7 = ((BaseFinderFeed) j5Var).getFeedObject().getId();
                RecyclerView recyclerView = this.f101166n.getRecyclerView();
                String string4 = jSONObjectB2.toString();
                kotlin.jvm.internal.o.f(string4, str3);
                fk2.f3.vb((fk2.f3) mVarC3, al2VarJ32, id7, recyclerView, 0, wk5.i0.r(string4, str7, str5, false), 0L, null, 104, null);
                i0Var.b(al2VarJ32, j5Var, 18);
            }
            t0 t0VarU = u();
            if (t0VarU instanceof vl) {
                com.tencent.mm.plugin.finder.activity.poi.uic.u0 u0Var2 = (com.tencent.mm.plugin.finder.activity.poi.uic.u0) zVar.a(context).e(com.tencent.mm.plugin.finder.activity.poi.uic.u0.class);
                if (!((vl) t0VarU).f105053m || u0Var2 == null) {
                    return;
                }
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", view, ph5.c1.j(new oh5.l("is_half_page_expanded", Integer.valueOf(u0Var2.R)), new oh5.l("view_id", "feed_item_in_poi_half_page")), 27051);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void G(s65.q3 reason) throws JSONException {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiFeedUIContract.PoiFeedViewCallback", "onPoiOnRefreshEnd", null);
        y00.i0 i0Var = ((vl) u()).f105052i;
        if (i0Var != null) {
            ((fg2.i0) i0Var).g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q(android.widget.TextView r3, java.lang.String r4, java.lang.Integer r5, di5.a r6) {
        /*
            r2 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r0 == 0) goto Lf
            if (r3 != 0) goto L9
            goto Le
        L9:
            r4 = 8
            r3.setVisibility(r4)
        Le:
            return
        Lf:
            if (r3 != 0) goto L12
            goto L16
        L12:
            r0 = 0
            r3.setVisibility(r0)
        L16:
            if (r3 != 0) goto L19
            goto L30
        L19:
            if (r5 == 0) goto L2c
            int r5 = r5.intValue()
            java.lang.Object[] r0 = new java.lang.Object[]{r4}
            com.tencent.mm.ui.MMActivity r1 = r2.f101159d
            java.lang.String r5 = r1.getString(r5, r0)
            if (r5 == 0) goto L2c
            goto L2d
        L2c:
            r5 = r4
        L2d:
            r3.setText(r5)
        L30:
            if (r6 == 0) goto L41
            if (r3 == 0) goto L41
            if (r4 == 0) goto L41
            java.lang.CharSequence r5 = r3.getText()
            java.lang.String r5 = r5.toString()
            r2.S(r3, r5, r4, r6)
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.cm.Q(android.widget.TextView, java.lang.String, java.lang.Integer, di5.a):void");
    }

    public final void S(TextView textView, String str, String str2, di5.a aVar) {
        int I = wk5.n0.I(str, str2, 0, false, 6, null);
        int length = str2.length() + I;
        if (I <= 0 || length > str.length()) {
            length = str.length();
            I = 0;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new bm(aVar, textView), I, length, 33);
        textView.setHighlightColor(textView.getContext().getResources().getColor(R.color.transparent));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        View view = this.A;
        return view == null ? this.f101159d.findViewById(com.tencent.mm.R.id.dg3) : view;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0016  */
    @Override // com.tencent.mm.plugin.finder.feed.j1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View q() {
        /*
            r14 = this;
            com.tencent.mm.plugin.finder.feed.t0 r0 = r14.u()
            boolean r1 = r0 instanceof com.tencent.mm.plugin.finder.feed.vl
            r2 = 0
            if (r1 == 0) goto Lc
            com.tencent.mm.plugin.finder.feed.vl r0 = (com.tencent.mm.plugin.finder.feed.vl) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            r1 = 0
            if (r0 == 0) goto L16
            boolean r0 = r0.f105053m
            r3 = 1
            if (r0 != r3) goto L16
            goto L17
        L16:
            r3 = r1
        L17:
            if (r3 == 0) goto Ld0
            r0 = 2131497526(0x7f0c1236, float:1.8618648E38)
            com.tencent.mm.ui.MMActivity r3 = r14.f101159d
            android.view.View r0 = android.view.View.inflate(r3, r0, r2)
            r14.f100629v = r0
            if (r0 == 0) goto L2e
            r4 = 2131311850(0x7f093cea, float:1.8242052E38)
            android.view.View r0 = r0.findViewById(r4)
            goto L2f
        L2e:
            r0 = r2
        L2f:
            r12 = 8
            if (r0 != 0) goto L34
            goto L76
        L34:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)
            r13.add(r4)
            java.util.Collections.reverse(r13)
            java.lang.Object[] r5 = r13.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedViewCallback"
            java.lang.String r7 = "getFooterView"
            java.lang.String r8 = "()Landroid/view/View;"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r4 = r0
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r4 = r13.get(r1)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r0.setVisibility(r4)
            java.lang.String r5 = "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedViewCallback"
            java.lang.String r6 = "getFooterView"
            java.lang.String r7 = "()Landroid/view/View;"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r4 = r0
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
        L76:
            android.view.View r0 = r14.f100629v
            if (r0 == 0) goto L81
            r2 = 2131311851(0x7f093ceb, float:1.8242054E38)
            android.view.View r2 = r0.findViewById(r2)
        L81:
            if (r2 != 0) goto L84
            goto Lc6
        L84:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)
            r0.add(r4)
            java.util.Collections.reverse(r0)
            java.lang.Object[] r5 = r0.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedViewCallback"
            java.lang.String r7 = "getFooterView"
            java.lang.String r8 = "()Landroid/view/View;"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r4 = r2
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.setVisibility(r0)
            java.lang.String r5 = "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedViewCallback"
            java.lang.String r6 = "getFooterView"
            java.lang.String r7 = "()Landroid/view/View;"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r4 = r2
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
        Lc6:
            com.tencent.mm.view.RefreshLoadMoreLayout r0 = r14.f101166n
            android.widget.ImageView r1 = new android.widget.ImageView
            r1.<init>(r3)
            r0.setLoadMoreFooter(r1)
        Ld0:
            android.view.View r0 = r14.f100629v
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.cm.q():android.view.View");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        ((xc0) this.f101170r).getClass();
        return new wc0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f101170r.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
