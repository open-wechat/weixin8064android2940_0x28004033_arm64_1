package pw0;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.ShowInfo;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.WordingInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.r3;
import gl.d4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nt0.w1;
import org.json.JSONObject;
import ph5.n0;
import tw4.e1;
import tw4.u7;
import uw0.p1;
import uw0.q0;
import uw0.y1;
import wd1.c0;

/* loaded from: classes13.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f331202a;

    /* renamed from: b, reason: collision with root package name */
    public int f331203b;

    /* renamed from: c, reason: collision with root package name */
    public String f331204c;

    /* renamed from: d, reason: collision with root package name */
    public final String f331205d;

    /* renamed from: e, reason: collision with root package name */
    public final String f331206e;

    /* renamed from: f, reason: collision with root package name */
    public final String f331207f;

    /* renamed from: g, reason: collision with root package name */
    public final String f331208g;

    /* renamed from: h, reason: collision with root package name */
    public a f331209h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f331210i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f331211j;

    /* renamed from: k, reason: collision with root package name */
    public g0 f331212k;

    /* renamed from: l, reason: collision with root package name */
    public p1 f331213l;

    /* renamed from: m, reason: collision with root package name */
    public c0 f331214m;

    /* renamed from: n, reason: collision with root package name */
    public final mw0.i f331215n;

    /* renamed from: o, reason: collision with root package name */
    public long f331216o;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f331217p;

    /* renamed from: q, reason: collision with root package name */
    public SubscribeMsgRequestDialogUiData f331218q;

    /* renamed from: r, reason: collision with root package name */
    public int f331219r;

    /* renamed from: s, reason: collision with root package name */
    public final rw0.b f331220s;

    public r(WeakReference weakReference, int i16, String bizUsername, String bizAppId, String subscribeUrl, String content, String extInfo, a aVar) {
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        kotlin.jvm.internal.o.g(bizAppId, "bizAppId");
        kotlin.jvm.internal.o.g(subscribeUrl, "subscribeUrl");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        this.f331202a = weakReference;
        this.f331203b = i16;
        this.f331204c = bizUsername;
        this.f331205d = bizAppId;
        this.f331206e = subscribeUrl;
        this.f331207f = content;
        this.f331208g = extInfo;
        this.f331209h = aVar;
        this.f331211j = new ArrayList();
        this.f331215n = mw0.l.f307374a.a("name_biz");
        this.f331216o = -1L;
        this.f331217p = new byte[]{0};
        this.f331220s = new rw0.b();
    }

    public final void a(Context context, int i16, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        String str;
        String str2;
        String str3;
        String str4;
        WeakReference weakReference;
        Context context2;
        String str5;
        String str6;
        String str7;
        String str8;
        r3 r3Var;
        ShowInfo showInfo = subscribeMsgRequestResult.f67674t;
        int i17 = showInfo != null ? showInfo.f67650d : -1;
        a aVar = this.f331209h;
        if (aVar != null && (r3Var = ((y1) aVar).f376412a.f67754f) != null) {
            r3Var.dismiss();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i16);
        int i18 = subscribeMsgRequestResult.f67677w;
        Integer numValueOf3 = Integer.valueOf(i18);
        String str9 = subscribeMsgRequestResult.f67678x;
        m2.j("MicroMsg.BrandSubscribeMsgRequestController", "dispatchSuccessResult showType: %s, action: %d, errCode: %d, errMsg: %s", numValueOf, numValueOf2, numValueOf3, str9);
        s sVar = s.f331221a;
        boolean z16 = i16 == 3 || i16 == 1;
        ShowInfo showInfo2 = subscribeMsgRequestResult.f67674t;
        if (!z16) {
            if (i16 == 2) {
                if (i17 == 1) {
                    b(2, jCurrentTimeMillis);
                    if (showInfo2 == null || (str = showInfo2.f67651e) == null) {
                        str = "";
                    }
                    if (showInfo2 == null || (str2 = showInfo2.f67652f) == null) {
                        str2 = "";
                    }
                    d(context, str, str2, new h(subscribeMsgRequestResult, this, i16));
                    return;
                }
                if (i17 == 2) {
                    b(3, jCurrentTimeMillis);
                    if (showInfo2 == null || (str3 = showInfo2.f67652f) == null) {
                        str3 = "";
                    }
                    e(str3, new i(subscribeMsgRequestResult, this, i16));
                    return;
                }
                if (i17 == 4) {
                    b(5, jCurrentTimeMillis);
                    if (showInfo2 == null || (str4 = showInfo2.f67652f) == null) {
                        str4 = "";
                    }
                    g gVar = new g(subscribeMsgRequestResult, this, i16);
                    if ((str4.length() > 0) && (weakReference = this.f331202a) != null && (context2 = (Context) weakReference.get()) != null) {
                        u7.h(context2, str4);
                    }
                    gVar.invoke();
                    return;
                }
                b(i17 != 0 ? i17 != 3 ? -1 : 4 : 1, jCurrentTimeMillis);
                if (i18 == 0) {
                    a aVar2 = this.f331209h;
                    if (aVar2 != null) {
                        ((y1) aVar2).c(subscribeMsgRequestResult);
                        return;
                    }
                    return;
                }
                a aVar3 = this.f331209h;
                if (aVar3 != null) {
                    ((y1) aVar3).a(i16, i18, str9);
                    return;
                }
                return;
            }
            return;
        }
        if (i17 != 0) {
            if (i17 == 1) {
                b(2, jCurrentTimeMillis);
                if (showInfo2 == null || (str5 = showInfo2.f67651e) == null) {
                    str5 = "";
                }
                if (showInfo2 == null || (str6 = showInfo2.f67652f) == null) {
                    str6 = "";
                }
                d(context, str5, str6, new b(subscribeMsgRequestResult, this, i16));
                return;
            }
            if (i17 == 2) {
                b(3, jCurrentTimeMillis);
                if (showInfo2 == null || (str7 = showInfo2.f67652f) == null) {
                    str7 = "";
                }
                e(str7, new c(subscribeMsgRequestResult, this, i16));
                return;
            }
            if (i17 == 3) {
                b(4, jCurrentTimeMillis);
                e eVar = new e(subscribeMsgRequestResult, this, i16);
                g0 g0VarB = e1.B(context, showInfo2 != null ? showInfo2.f67652f : null, showInfo2 != null ? showInfo2.f67651e : null, context.getString(R.string.jnd), context.getString(R.string.f46319sg), false, new l(this, eVar, context, subscribeMsgRequestResult), new m(eVar));
                this.f331212k = g0VarB;
                if (g0VarB != null) {
                    g0VarB.setCanceledOnTouchOutside(false);
                    return;
                }
                return;
            }
            if (i17 != 4) {
                b(-1, jCurrentTimeMillis);
                String string = context.getString(R.string.jnf);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                e(string, new f(subscribeMsgRequestResult, this, i16));
                return;
            }
            b(5, jCurrentTimeMillis);
            if (showInfo2 == null || (str8 = showInfo2.f67652f) == null) {
                str8 = "";
            }
            e(str8, new d(subscribeMsgRequestResult, this, i16));
            return;
        }
        if (i18 != 0) {
            a aVar4 = this.f331209h;
            if (aVar4 != null) {
                ((y1) aVar4).a(i16, i18, str9);
                return;
            }
            return;
        }
        b(1, jCurrentTimeMillis);
        ArrayList<SubscribeMsgTmpItem> arrayList = subscribeMsgRequestResult.f67665h;
        if (arrayList.isEmpty()) {
            m2.s("MicroMsg.BrandSubscribeMsgRequestController", "showSubscribeRequestDialog list is empty and not show dialog", null);
            a aVar5 = this.f331209h;
            if (aVar5 != null) {
                ((y1) aVar5).a(this.f331203b, 10002, "template list empty");
            }
            z = false;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (SubscribeMsgTmpItem subscribeMsgTmpItem : arrayList) {
                arrayList2.add(new q0(subscribeMsgTmpItem.f67685h == 1, subscribeMsgTmpItem.f67682e, subscribeMsgTmpItem.f67686i, subscribeMsgTmpItem.f67683f, subscribeMsgTmpItem.f67684g));
                rw0.b bVar = this.f331220s;
                bVar.f350266d.add(subscribeMsgTmpItem.f67683f);
                bVar.f350267e.add(Integer.valueOf(subscribeMsgTmpItem.f67685h == 0 ? 0 : 1));
            }
            SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) n0.X(arrayList);
            int i19 = subscribeMsgTmpItem2 != null ? subscribeMsgTmpItem2.f67684g : 2;
            int size = arrayList2.size();
            int i26 = subscribeMsgRequestResult.f67673s;
            boolean z17 = size == 1 && i26 == 1;
            m2.j("MicroMsg.BrandSubscribeMsgRequestController", "showSubscribeRequestDialog size: %d, showStyle: %d, singleMode: %b, templateType: %d", Integer.valueOf(arrayList2.size()), Integer.valueOf(i26), Boolean.valueOf(z17), Integer.valueOf(i19));
            n nVar = new n(context, arrayList2, z17, new o(this, subscribeMsgRequestResult));
            this.f331213l = nVar;
            nVar.W = new p(this);
            String str10 = subscribeMsgRequestResult.f67675u;
            if (str10 == null) {
                str10 = "";
            }
            nVar.T = str10;
            TextView textView = nVar.f376361p;
            textView.setText(str10);
            textView.setContentDescription(nVar.T);
            p1 p1Var = this.f331213l;
            if (p1Var != null) {
                String str11 = subscribeMsgRequestResult.f67676v;
                if (str11 == null) {
                    str11 = "";
                }
                p1Var.k(str11);
            }
            if (z17) {
                ((q0) n0.V(arrayList2)).f376372a = true;
            }
            p1 p1Var2 = this.f331213l;
            if (p1Var2 != null) {
                String value = subscribeMsgRequestResult.f67663f;
                kotlin.jvm.internal.o.g(value, "value");
                TextView textView2 = p1Var2.f376360o;
                textView2.setText(value);
                textView2.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
                textView2.getPaint().setStrokeWidth(0.8f);
            }
            p1 p1Var3 = this.f331213l;
            if (p1Var3 != null) {
                String value2 = subscribeMsgRequestResult.f67662e;
                kotlin.jvm.internal.o.g(value2, "value");
                p1Var3.M = value2;
            }
            p1 p1Var4 = this.f331213l;
            WordingInfo wordingInfo = subscribeMsgRequestResult.f67668n;
            if (p1Var4 != null) {
                kotlin.jvm.internal.o.d(wordingInfo);
                String value3 = wordingInfo.f67701d;
                kotlin.jvm.internal.o.g(value3, "value");
                TextView textView3 = p1Var4.f376359n;
                textView3.setText(value3);
                textView3.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
                textView3.getPaint().setStrokeWidth(0.8f);
            }
            p1 p1Var5 = this.f331213l;
            if (p1Var5 != null) {
                kotlin.jvm.internal.o.d(wordingInfo);
                String value4 = wordingInfo.f67702e;
                kotlin.jvm.internal.o.g(value4, "value");
                p1Var5.f376364s.setText(value4);
            }
            p1 p1Var6 = this.f331213l;
            if (p1Var6 != null) {
                kotlin.jvm.internal.o.d(wordingInfo);
                String value5 = wordingInfo.f67703f;
                kotlin.jvm.internal.o.g(value5, "value");
                p1Var6.f376363r.setText(value5);
            }
            p1 p1Var7 = this.f331213l;
            if (p1Var7 != null) {
                p1Var7.V = R.drawable.bhm;
            }
            if (p1Var7 != null) {
                kotlin.jvm.internal.o.d(wordingInfo);
                String str12 = wordingInfo.f67705h;
                if (str12 == null) {
                    str12 = "";
                }
                p1Var7.N = str12;
            }
            p1 p1Var8 = this.f331213l;
            if (p1Var8 != null) {
                boolean z18 = !subscribeMsgRequestResult.f67666i;
                p1Var8.Q = z18;
                View view = p1Var8.f376371z;
                int i27 = z18 ? 0 : 8;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(Integer.valueOf(i27));
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog", "setShowAlwaysKeepView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog", "setShowAlwaysKeepView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            p1 p1Var9 = this.f331213l;
            if (p1Var9 != null) {
                boolean z19 = !subscribeMsgRequestResult.f67667m;
                p1Var9.S = z19;
                p1Var9.f376370y.setVisibility(z19 ? 0 : 8);
            }
            p1 p1Var10 = this.f331213l;
            if ((p1Var10 != null && p1Var10.Q) && p1Var10 != null) {
                kotlin.jvm.internal.o.d(wordingInfo);
                p1Var10.h(wordingInfo.f67704g);
            }
            p1 p1Var11 = this.f331213l;
            if ((p1Var11 != null && p1Var11.S) && p1Var11 != null) {
                kotlin.jvm.internal.o.d(wordingInfo);
                String value6 = wordingInfo.f67706i;
                kotlin.jvm.internal.o.g(value6, "value");
                p1Var11.R = value6;
                TextView textView4 = p1Var11.f376370y;
                textView4.setVisibility(0);
                textView4.setText(p1Var11.R);
            }
            Object[] objArr = new Object[2];
            p1 p1Var12 = this.f331213l;
            objArr[0] = p1Var12 != null ? Boolean.valueOf(p1Var12.Q) : null;
            p1 p1Var13 = this.f331213l;
            objArr[1] = p1Var13 != null ? Boolean.valueOf(p1Var13.S) : null;
            m2.j("MicroMsg.BrandSubscribeMsgRequestController", "showSubscribeMsgRequestDialog showAlways: %s, showReject: %s", objArr);
            p1 p1Var14 = this.f331213l;
            if (p1Var14 != null) {
                p1Var14.L = new q(this);
            }
            if (this.f331214m == null) {
                this.f331214m = new c0(context, null);
                if (context instanceof Activity) {
                    ((Activity) context).addContentView(this.f331214m, new ViewGroup.LayoutParams(-1, -2));
                }
            }
            p1 p1Var15 = this.f331213l;
            if (p1Var15 != null) {
                p1Var15.j(2);
            }
            c0 c0Var = this.f331214m;
            if (c0Var != null) {
                c0Var.b(this.f331213l);
            }
            rw0.e eVar2 = rw0.e.f350287a;
            int size2 = arrayList2.size();
            m2.j("MicroMsg.SubscribeMsgReporter", "createSession templateCount: %d", Integer.valueOf(size2));
            System.currentTimeMillis();
            rw0.e.f350290d = size2;
            ((ArrayList) rw0.e.f350288b).clear();
            ((ArrayList) rw0.e.f350289c).clear();
            if (size2 > 0) {
                ArrayList arrayList4 = new ArrayList(size2);
                for (int i28 = 0; i28 < size2; i28++) {
                    arrayList4.add(0);
                }
                rw0.e.f350289c = arrayList4;
            }
        }
        a aVar6 = this.f331209h;
        if (aVar6 != null) {
            ((y1) aVar6).b(z, subscribeMsgRequestResult);
        }
    }

    public final void b(int i16, long j16) {
        if (this.f331219r == 1) {
            rw0.e eVar = rw0.e.f350287a;
            String bizUsername = this.f331204c;
            kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
            String content = this.f331207f;
            kotlin.jvm.internal.o.g(content, "content");
            ql3.f.INSTANCE.c(17639, w1.s() + '#' + bizUsername + '#' + j16, Integer.valueOf(i16), content);
        }
    }

    public final void c() {
        int i16 = this.f331203b;
        mw0.i iVar = this.f331215n;
        String str = this.f331208g;
        String str2 = this.f331205d;
        if (i16 != 1) {
            if (i16 == 2) {
                String str3 = this.f331204c;
                ArrayList arrayList = this.f331210i;
                kotlin.jvm.internal.o.d(arrayList);
                m2.j("MicroMsg.BrandSubscribeMsgRequestController", "doSubscribeMsg bizUsername: %s, appId: %s, template size: %s", str3, str2, Integer.valueOf(arrayList.size()));
                mw0.m mVar = new mw0.m();
                mVar.f307383h = true;
                String str4 = this.f331204c;
                kotlin.jvm.internal.o.g(str4, "<set-?>");
                mVar.f307376a = str4;
                kotlin.jvm.internal.o.g(str2, "<set-?>");
                mVar.f307377b = str2;
                List list = mVar.f307378c;
                ArrayList arrayList2 = this.f331210i;
                kotlin.jvm.internal.o.d(arrayList2);
                ((ArrayList) list).addAll(arrayList2);
                mVar.f307379d = true;
                byte[] bArr = this.f331217p;
                kotlin.jvm.internal.o.g(bArr, "<set-?>");
                mVar.f307380e = bArr;
                mVar.f307381f = this.f331218q;
                kotlin.jvm.internal.o.g(str, "<set-?>");
                mVar.f307382g = str;
                mVar.f307384i = new j(this);
                this.f331216o = iVar != null ? ((ow0.g) iVar).m(mVar) : -1L;
                return;
            }
            if (i16 != 3) {
                return;
            }
        }
        String str5 = this.f331206e;
        boolean z16 = str5.length() == 0;
        ArrayList arrayList3 = this.f331211j;
        if (z16 && arrayList3.isEmpty()) {
            a aVar = this.f331209h;
            if (aVar != null) {
                ((y1) aVar).a(this.f331203b, 10001, "templateIdList empty");
                return;
            }
            return;
        }
        if (str.length() > 0) {
            String strOptString = new JSONObject(str).optString(d4.COL_USERNAME);
            kotlin.jvm.internal.o.d(strOptString);
            if (strOptString.length() > 0) {
                this.f331204c = strOptString;
            }
        }
        m2.j("MicroMsg.BrandSubscribeMsgRequestController", "getSubscribeMsgTemplateList bizUsername: %s, bizAppId: %s, url: %s, templateIdList size: %s", this.f331204c, str2, str5, Integer.valueOf(arrayList3.size()));
        String str6 = this.f331204c;
        rw0.b bVar = this.f331220s;
        bVar.getClass();
        kotlin.jvm.internal.o.g(str6, "<set-?>");
        bVar.f350263a = str6;
        kotlin.jvm.internal.o.g(str2, "<set-?>");
        bVar.f350264b = str2;
        try {
            if (str.length() > 0) {
                String strOptString2 = new JSONObject(str).optString("sessionid");
                kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                bVar.f350265c = strOptString2;
            }
        } catch (Exception unused) {
        }
        k kVar = new k(this);
        if (this.f331204c.length() > 0) {
            if (iVar != null) {
                String username = this.f331204c;
                kotlin.jvm.internal.o.g(username, "username");
                sw0.b bVar2 = ((ow0.g) iVar).f322724b;
                bVar2.getClass();
                m2.j("MicroMsg.SubscribeMsgDataLoader", "getSubscribeListByUsername username: %s, url: %s, templateIdList size: %s", username, str5, Integer.valueOf(arrayList3.size()));
                sw0.a aVar2 = bVar2.f359380a;
                if (aVar2 != null) {
                    tw0.i iVar2 = new tw0.i(username, "", str5, arrayList3, str, aVar2, kVar);
                    sw0.o.f359407a.b(aVar2, iVar2);
                    jHashCode = iVar2.hashCode();
                }
            }
            this.f331216o = jHashCode;
            return;
        }
        if (!(str2.length() > 0)) {
            a aVar3 = this.f331209h;
            if (aVar3 != null) {
                ((y1) aVar3).a(this.f331203b, -1, "username or appId invalid");
                return;
            }
            return;
        }
        if (iVar != null) {
            sw0.b bVar3 = ((ow0.g) iVar).f322724b;
            bVar3.getClass();
            m2.j("MicroMsg.SubscribeMsgDataLoader", "getSubscribeListByAppId appId: %s, url: %s, templateIdList size: %s", str2, str5, Integer.valueOf(arrayList3.size()));
            sw0.a aVar4 = bVar3.f359380a;
            if (aVar4 != null) {
                tw0.i iVar3 = new tw0.i("", str2, str5, arrayList3, str, aVar4, kVar);
                sw0.o.f359407a.b(aVar4, iVar3);
                jHashCode = iVar3.hashCode();
            }
        }
        this.f331216o = jHashCode;
    }

    public final void d(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener) {
        if (!(str2.length() > 0)) {
            str2 = context.getString(R.string.jne);
            kotlin.jvm.internal.o.d(str2);
        }
        e1.D(context, str2, str, context.getResources().getString(R.string.f46426vj), false, onClickListener);
    }

    public final void e(String str, di5.a aVar) {
        WeakReference weakReference;
        Context context;
        if ((str.length() > 0) && (weakReference = this.f331202a) != null && (context = (Context) weakReference.get()) != null) {
            co.a.makeText(context, str, 0).show();
        }
        aVar.invoke();
    }
}
