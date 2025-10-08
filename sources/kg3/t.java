package kg3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.y1;
import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import qp4.m1;
import rg0.j1;
import wq4.b5;
import wq4.c5;
import wq4.d5;
import wq4.e5;
import wq4.h5;
import wq4.hk;
import wq4.sj;

/* loaded from: classes13.dex */
public final class t {

    /* renamed from: a */
    public static final t f289346a = new t();

    /* renamed from: b */
    public static WeakReference f289347b;

    public final void a(ig3.f itemStatus, int i16, int i17, Integer num) {
        BizProfileDataFetcher bizProfileDataFetcher;
        int i18;
        LinkedList linkedList;
        boolean z16;
        BizProfileDataFetcher bizProfileDataFetcher2;
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        int iOrdinal = itemStatus.ordinal();
        Object[] objArr = null;
        if (iOrdinal != 0) {
            if (iOrdinal != 3) {
                m2.s("FeatureMsgUtil", "handleDeleteAftermath: unknown itemStatus " + itemStatus, null);
                return;
            } else {
                com.tencent.mm.plugin.profile.ui.tab.m.f145284a.a(i16);
                WeakReference weakReference = f289347b;
                if (weakReference == null || (bizProfileDataFetcher2 = (BizProfileDataFetcher) weakReference.get()) == null) {
                    return;
                }
                bizProfileDataFetcher2.e();
                return;
            }
        }
        WeakReference weakReference2 = f289347b;
        int i19 = 1;
        if (weakReference2 != null && (bizProfileDataFetcher = (BizProfileDataFetcher) weakReference2.get()) != null) {
            if (i16 == 0 || i17 == -1) {
                m2.s("MicroMsg.BizProfileDataFetcher", "updateBizProfileInfo " + i16 + ", " + i17, null);
            } else {
                hk hkVar = bizProfileDataFetcher.f145195m;
                sj sjVar = hkVar.f400832f;
                if (sjVar == null || (linkedList = sjVar.f409895d) == null) {
                    i18 = 0;
                } else {
                    Iterator it = linkedList.iterator();
                    kotlin.jvm.internal.o.f(it, "iterator(...)");
                    i18 = 0;
                    while (it.hasNext()) {
                        h5 h5Var = (h5) it.next();
                        e5 e5Var = h5Var.f400534i;
                        if (e5Var.f397929d.f395306d == i16) {
                            if (e5Var.f397930e.size() == i19) {
                                m2.j("MicroMsg.BizProfileDataFetcher", "delete msg " + i16 + " and index " + i17, objArr);
                                it.remove();
                                i18 = i19;
                            } else {
                                int iIndexOf = linkedList.indexOf(h5Var);
                                LinkedList linkedList2 = new LinkedList(h5Var.f400534i.f397930e);
                                Iterator it5 = linkedList2.iterator();
                                kotlin.jvm.internal.o.f(it5, "iterator(...)");
                                while (true) {
                                    if (!it5.hasNext()) {
                                        z16 = false;
                                        break;
                                    } else if (((d5) it5.next()).f397104g == i17) {
                                        it5.remove();
                                        z16 = true;
                                        break;
                                    }
                                }
                                if (z16) {
                                    h5Var.f400534i.f397930e = linkedList2;
                                    if (iIndexOf != -1) {
                                        linkedList.set(iIndexOf, h5Var);
                                        i19 = 1;
                                        objArr = null;
                                        i18 = 1;
                                    }
                                }
                            }
                        }
                        i19 = 1;
                        objArr = null;
                    }
                }
                if (i18 != 0) {
                    try {
                        cg3.z.c(hkVar);
                    } catch (IOException e16) {
                        m2.n("MicroMsg.BizProfileDataFetcher", e16, "profileInfo.parseFrom", new Object[0]);
                    }
                }
                bizProfileDataFetcher.f145200r.setValue(new hg3.f(i16, i17));
            }
        }
        if (num != null && num.intValue() == 1) {
            com.tencent.mm.plugin.profile.ui.tab.m.f145284a.a(i16);
        }
    }

    public final void b(View itemView, int i16) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.dy9);
        View viewFindViewById2 = itemView.findViewById(R.id.rki);
        if (i16 == 0) {
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 != 1) {
            if (viewFindViewById != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (viewFindViewById != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById2 == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil", "initCompoundDivider", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.content.Context r17, ig3.j r18, wq4.h5 r19, android.view.View r20, android.view.View r21, di5.l r22) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kg3.t.c(android.content.Context, ig3.j, wq4.h5, android.view.View, android.view.View, di5.l):void");
    }

    public final void d(Context mContext, TextView timeStampTv, ImageView failedIconTv, h5 bizMessage, ig3.f itemStatus) {
        String strD;
        LinkedList linkedList;
        d5 d5Var;
        LinkedList linkedList2;
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(timeStampTv, "timeStampTv");
        kotlin.jvm.internal.o.g(failedIconTv, "failedIconTv");
        kotlin.jvm.internal.o.g(bizMessage, "bizMessage");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        int i16 = bizMessage.f400536n;
        l0[] l0VarArr = l0.f289294d;
        String string = "";
        if (i16 == 2) {
            timeStampTv.setTextColor(mContext.getResources().getColor(R.color.FG_0_CARE));
            timeStampTv.setText(mContext.getResources().getString(R.string.bbs));
            String str = null;
            m2.j("FeatureMsgUtil", "author featured tips displayed", null);
            fg3.b bVar = new fg3.b();
            bVar.f229204a = 1902;
            bVar.f229205b = true;
            e5 e5Var = bizMessage.f400534i;
            if (((e5Var == null || (linkedList2 = e5Var.f397930e) == null) ? -1 : linkedList2.size()) > 0) {
                e5 e5Var2 = bizMessage.f400534i;
                if (e5Var2 != null && (linkedList = e5Var2.f397930e) != null && (d5Var = (d5) linkedList.get(0)) != null) {
                    str = d5Var.f397105h;
                }
                if (str != null) {
                    string = str;
                }
            }
            bVar.f229206c = string;
            fg3.a aVar = fg3.a.f229200a;
            Map map = fg3.a.f229202c;
            ((HashMap) map).remove(1901);
            if (((HashMap) map).containsKey(1903)) {
                return;
            }
            aVar.a(bVar);
            return;
        }
        timeStampTv.setTextColor(mContext.getResources().getColor(R.color.FG_2));
        if (itemStatus == ig3.f.f269928h) {
            failedIconTv.setVisibility(8);
            timeStampTv.setText(mContext.getResources().getString(R.string.n9t));
            return;
        }
        if (itemStatus == ig3.f.f269927g) {
            failedIconTv.setVisibility(0);
            timeStampTv.setText(mContext.getResources().getString(R.string.n9s));
            return;
        }
        failedIconTv.setVisibility(8);
        k0 k0Var = k0.f289291a;
        long j16 = bizMessage.f400529d.f405390f * 1000;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        if (j16 >= 3600000) {
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
            GregorianCalendar gregorianCalendar3 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
            gregorianCalendar3.setTimeInMillis(j16);
            long timeInMillis = j16 - gregorianCalendar2.getTimeInMillis();
            if (timeInMillis <= 0 || timeInMillis > 86400000) {
                long j17 = timeInMillis + 86400000;
                if (j17 <= 0 || j17 > 86400000) {
                    long j18 = timeInMillis + 604800000;
                    if (j18 <= 0 || j18 > 604800000) {
                        boolean zJ = k2.j();
                        if (gregorianCalendar2.get(1) == gregorianCalendar3.get(1)) {
                            if (zJ) {
                                strD = m1.d(mContext.getString(R.string.fc2), j16 / 1000);
                                kotlin.jvm.internal.o.d(strD);
                            } else {
                                strD = String.format("%s %d", Arrays.copyOf(new Object[]{k0Var.a(gregorianCalendar3.get(2)), Integer.valueOf(gregorianCalendar3.get(5))}, 2));
                                kotlin.jvm.internal.o.f(strD, "format(...)");
                            }
                        } else if (zJ) {
                            strD = m1.d(mContext.getString(R.string.fcl), j16 / 1000);
                            kotlin.jvm.internal.o.d(strD);
                        } else {
                            strD = String.format("%s %d, %d", Arrays.copyOf(new Object[]{k0Var.a(gregorianCalendar3.get(2)), Integer.valueOf(gregorianCalendar3.get(5)), Integer.valueOf(gregorianCalendar3.get(1))}, 3));
                            kotlin.jvm.internal.o.f(strD, "format(...)");
                        }
                        string = strD;
                    } else {
                        int i17 = gregorianCalendar3.get(7) - 1;
                        string = a3.f181960a.getResources().getStringArray(R.array.ae)[(i17 != 0 ? i17 : 7) - 1];
                        kotlin.jvm.internal.o.f(string, "get(...)");
                    }
                } else {
                    string = mContext.getString(R.string.fdi);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
            } else {
                string = mContext.getString(R.string.fd_);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
        }
        timeStampTv.setText(string);
    }

    public final void e(Context mContext, ig3.j adapter, View itemView, h5 h5Var, d5 detail, b5 base, int i16, ig3.f itemStatus, boolean z16) {
        o oVar;
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(detail, "detail");
        kotlin.jvm.internal.o.g(base, "base");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.q.f89041a.e(detail.f397105h, detail.f397111p, "");
        itemView.setOnClickListener(new s(detail, itemStatus, mContext, adapter, h5Var, z16, base, i16));
        itemView.setTag(new f(h5Var, detail, itemStatus));
        if (adapter.f269969i) {
            if (adapter.f269980w == null) {
                adapter.f269980w = new o(mContext);
            }
            oVar = adapter.f269980w;
            kotlin.jvm.internal.o.e(oVar, "null cannot be cast to non-null type com.tencent.mm.plugin.profile.ui.tab.msg.holder.FeatureMsgUtil.ProfileItemLongClickListener");
        } else {
            oVar = null;
        }
        itemView.setOnLongClickListener(oVar);
    }

    public final void f(h5 bizMessage, String userName) {
        e5 e5Var;
        LinkedList linkedList;
        String str;
        kotlin.jvm.internal.o.g(bizMessage, "bizMessage");
        kotlin.jvm.internal.o.g(userName, "userName");
        ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
        if (p1.e(16)) {
            sj1.u uVar = (sj1.u) j1.s(sj1.u.class);
            LinkedList<d5> DetailInfo = bizMessage.f400534i.f397930e;
            kotlin.jvm.internal.o.f(DetailInfo, "DetailInfo");
            ArrayList arrayList = new ArrayList(ph5.d0.q(DetailInfo, 10));
            for (d5 d5Var : DetailInfo) {
                arrayList.add(ph5.c0.i(d5Var.f397105h, String.valueOf(d5Var.f397111p), userName));
            }
            ((rj1.f0) uVar).w(arrayList, 126);
            if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_biz_brand_cover_image_preload_enable_android, false) || (e5Var = bizMessage.f400534i) == null || (linkedList = e5Var.f397930e) == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedList.iterator();
            while (true) {
                String str2 = null;
                if (!it.hasNext()) {
                    break;
                }
                c5 c5Var = ((d5) it.next()).f397115q1;
                if (c5Var != null && (str = c5Var.f396160d) != null) {
                    if (str.length() > 0) {
                        str2 = str;
                    }
                }
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            if (!(!arrayList2.isEmpty())) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                m2.j("FeatureMsgUtil", "preloadPics size=" + arrayList2.size(), null);
                y1.f89107a.c(arrayList2, 126);
            }
        }
    }
}
