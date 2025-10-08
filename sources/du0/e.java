package du0;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.msgsubscription.report.SubscribeMsgReporter$SubscribeMsgSettingReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import mw0.i;
import mw0.l;
import ow0.g;
import uw0.f;
import uw0.g0;
import uw0.j;

/* loaded from: classes13.dex */
public final class e extends qw0.a {

    /* renamed from: b, reason: collision with root package name */
    public boolean f216048b;

    /* renamed from: d, reason: collision with root package name */
    public SubscribeMsgSettingData f216050d;

    /* renamed from: i, reason: collision with root package name */
    public Activity f216055i;

    /* renamed from: c, reason: collision with root package name */
    public final i f216049c = l.f307374a.a("name_biz");

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f216051e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public boolean f216052f = true;

    /* renamed from: g, reason: collision with root package name */
    public String f216053g = "";

    /* renamed from: h, reason: collision with root package name */
    public final SubscribeMsgReporter$SubscribeMsgSettingReportInfo f216054h = new SubscribeMsgReporter$SubscribeMsgSettingReportInfo();

    /* renamed from: j, reason: collision with root package name */
    public final d f216056j = new d(this);

    @Override // qw0.c
    public void a(String bizUsername, qw0.b l16) {
        o.g(bizUsername, "bizUsername");
        o.g(l16, "l");
        Activity activity = this.f216055i;
        if (activity == null) {
            o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            throw null;
        }
        SubscribeMsgRequestResult subscribeMsgRequestResult = (SubscribeMsgRequestResult) activity.getIntent().getParcelableExtra("key_biz_data");
        this.f216053g = bizUsername;
        if (subscribeMsgRequestResult != null) {
            SubscribeMsgSettingData subscribeMsgSettingData = new SubscribeMsgSettingData(subscribeMsgRequestResult, false, 2, null);
            this.f216050d = subscribeMsgSettingData;
            this.f216048b = subscribeMsgSettingData.f67715e;
            i(subscribeMsgRequestResult.f67665h);
            SubscribeMsgSettingData subscribeMsgSettingData2 = this.f216050d;
            o.d(subscribeMsgSettingData2);
            ((j) l16).a(subscribeMsgSettingData2);
            j(this.f216050d);
            rw0.e.d(1, this.f216054h);
            return;
        }
        Activity activity2 = this.f216055i;
        if (activity2 == null) {
            o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            throw null;
        }
        if (!activity2.getIntent().getBooleanExtra("key_need_load_from_remote", false)) {
            m2.e("MicroMsg.BizSubscribeMsgManagerUI", "getSubscribeMsgList ERROR", null);
            return;
        }
        i iVar = this.f216049c;
        if (iVar != null) {
            ((g) iVar).k(bizUsername, new c(this, l16));
        }
    }

    @Override // qw0.c
    public void b(boolean z16) {
        this.f216048b = z16;
    }

    @Override // qw0.c
    public f c(MMActivity activity) {
        o.g(activity, "activity");
        return new g0(activity, new a(this, activity));
    }

    @Override // qw0.a
    public void d(Activity activity) {
        o.g(activity, "activity");
        this.f216055i = activity;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SubscribeMsgReporter$SubscribeMsgSettingReportInfo subscribeMsgReporter$SubscribeMsgSettingReportInfo = this.f216054h;
        subscribeMsgReporter$SubscribeMsgSettingReportInfo.f67721f = jCurrentTimeMillis;
        Intent intent = activity.getIntent();
        subscribeMsgReporter$SubscribeMsgSettingReportInfo.f67719d = intent != null ? intent.getIntExtra("key_enter_scene", 0) : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    @Override // qw0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(android.app.Activity r8) {
        /*
            r7 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r8, r0)
            r8 = 3
            java.lang.Object[] r8 = new java.lang.Object[r8]
            boolean r0 = r7.f216048b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 0
            r8[r1] = r0
            com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData r0 = r7.f216050d
            r2 = 0
            if (r0 == 0) goto L1d
            boolean r0 = r0.f67715e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L1e
        L1d:
            r0 = r2
        L1e:
            r3 = 1
            r8[r3] = r0
            boolean r0 = r7.f216052f
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4 = 2
            r8[r4] = r0
            java.lang.String r0 = "onPause updateSubscribeMsgListAsync isSubscribeMsgOpened: %b, origin opened: %s, needUpdate: %b"
            java.lang.String r4 = "MicroMsg.BizSubscribeMsgSettingPagePresenter"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r8)
            com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData r8 = r7.f216050d
            if (r8 == 0) goto L38
            java.util.List r0 = r8.f67716f
            goto L39
        L38:
            r0 = r2
        L39:
            java.util.HashMap r5 = r7.f216051e
            if (r0 == 0) goto La5
            boolean r0 = r7.f216052f
            if (r0 == 0) goto La5
            if (r8 == 0) goto L46
            java.util.List r8 = r8.f67716f
            goto L47
        L46:
            r8 = r2
        L47:
            java.util.List r8 = r7.h(r5, r8)
            r0 = r8
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r3
            if (r0 != 0) goto L64
            com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData r0 = r7.f216050d
            if (r0 == 0) goto L61
            boolean r0 = r0.f67715e
            boolean r6 = r7.f216048b
            if (r0 != r6) goto L61
            r0 = r3
            goto L62
        L61:
            r0 = r1
        L62:
            if (r0 != 0) goto L65
        L64:
            r1 = r3
        L65:
            if (r1 == 0) goto L9f
            mw0.m r0 = new mw0.m
            r0.<init>()
            qw0.d r1 = r7.f340553a
            if (r1 == 0) goto L98
            com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI r1 = (com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI) r1
            java.lang.String r1 = r1.f67730e
            java.lang.String r2 = "<set-?>"
            kotlin.jvm.internal.o.g(r1, r2)
            r0.f307376a = r1
            java.util.List r1 = r0.f307378c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.addAll(r8)
            boolean r8 = r7.f216048b
            r0.f307379d = r8
            du0.d r8 = r7.f216056j
            r0.f307384i = r8
            r0.f307385j = r3
            r0.f307386k = r3
            mw0.i r8 = r7.f216049c
            if (r8 == 0) goto La5
            ow0.g r8 = (ow0.g) r8
            r8.m(r0)
            goto La5
        L98:
            java.lang.String r8 = "view"
            kotlin.jvm.internal.o.o(r8)
            throw r2
        L9f:
            java.lang.String r8 = "updatedList is empty and no need to update"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r8, r2)
        La5:
            r5.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: du0.e.e(android.app.Activity):void");
    }

    @Override // qw0.a
    public void f(Activity activity) {
        o.g(activity, "activity");
        this.f216052f = activity.getIntent().getBooleanExtra("key_need_update", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    @Override // qw0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(android.app.Activity r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: du0.e.g(android.app.Activity):void");
    }

    public final List h(HashMap map, List list) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it.next();
                SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) map.get(subscribeMsgTmpItem.f67683f);
                boolean z16 = false;
                if (subscribeMsgTmpItem2 != null && (str = subscribeMsgTmpItem2.f67683f) != null && str.equals(subscribeMsgTmpItem.f67683f)) {
                    z16 = true;
                }
                if (!z16) {
                    arrayList.add(subscribeMsgTmpItem);
                } else if (subscribeMsgTmpItem2.f67687m != subscribeMsgTmpItem.f67687m) {
                    arrayList.add(subscribeMsgTmpItem);
                }
            }
        }
        return arrayList;
    }

    public final void i(List list) {
        HashMap map = this.f216051e;
        map.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it.next();
                String templateId = subscribeMsgTmpItem.f67683f;
                int i16 = subscribeMsgTmpItem.f67684g;
                int i17 = subscribeMsgTmpItem.f67685h;
                int i18 = subscribeMsgTmpItem.f67687m;
                boolean z16 = subscribeMsgTmpItem.f67688n;
                String title = subscribeMsgTmpItem.f67682e;
                o.g(title, "title");
                o.g(templateId, "templateId");
                ArrayList keyWordList = subscribeMsgTmpItem.f67686i;
                o.g(keyWordList, "keyWordList");
                String sceneDesc = subscribeMsgTmpItem.f67681d;
                o.g(sceneDesc, "sceneDesc");
                map.put(templateId, new SubscribeMsgTmpItem(title, templateId, i16, i17, keyWordList, i18, z16, sceneDesc, "", false, -1, false, false, "", false, false, 0, 0));
            }
        }
    }

    public final void j(SubscribeMsgSettingData subscribeMsgSettingData) {
        if (subscribeMsgSettingData == null) {
            return;
        }
        String str = this.f216053g;
        SubscribeMsgReporter$SubscribeMsgSettingReportInfo subscribeMsgReporter$SubscribeMsgSettingReportInfo = this.f216054h;
        subscribeMsgReporter$SubscribeMsgSettingReportInfo.getClass();
        o.g(str, "<set-?>");
        subscribeMsgReporter$SubscribeMsgSettingReportInfo.f67720e = str;
        subscribeMsgReporter$SubscribeMsgSettingReportInfo.f67722g = subscribeMsgSettingData.f67715e;
        subscribeMsgReporter$SubscribeMsgSettingReportInfo.f67723h = subscribeMsgSettingData.f67716f.size();
        for (SubscribeMsgTmpItem subscribeMsgTmpItem : subscribeMsgSettingData.f67716f) {
            subscribeMsgReporter$SubscribeMsgSettingReportInfo.f67724i.add(subscribeMsgTmpItem.f67683f);
            subscribeMsgReporter$SubscribeMsgSettingReportInfo.f67725m.add(Integer.valueOf(subscribeMsgTmpItem.f67684g));
            subscribeMsgReporter$SubscribeMsgSettingReportInfo.f67726n.add(subscribeMsgTmpItem.f67682e);
            subscribeMsgReporter$SubscribeMsgSettingReportInfo.f67727o.add(Integer.valueOf(subscribeMsgTmpItem.f67687m));
        }
    }
}
