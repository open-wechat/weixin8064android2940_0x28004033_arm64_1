package b24;

import ah0.v;
import android.content.res.Resources;
import b24.j;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView;
import com.tencent.mm.plugin.story.model.sync.ContactSyncFetcher$snsPermissionNotifyListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.r;
import ht4.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import v14.w;

/* loaded from: classes4.dex */
public final class o implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o f11344d = new o();

    /* renamed from: e, reason: collision with root package name */
    public static final Map f11345e = Collections.synchronizedMap(new ConcurrentHashMap());

    /* renamed from: f, reason: collision with root package name */
    public static final Map f11346f = Collections.synchronizedMap(new ConcurrentHashMap());

    /* renamed from: g, reason: collision with root package name */
    public static final List f11347g = Collections.synchronizedList(new LinkedList());

    /* renamed from: h, reason: collision with root package name */
    public static final List f11348h = Collections.synchronizedList(new LinkedList());

    /* renamed from: i, reason: collision with root package name */
    public static final List f11349i = Collections.synchronizedList(new LinkedList());

    /* renamed from: m, reason: collision with root package name */
    public static final List f11350m = Collections.synchronizedList(new LinkedList());

    /* renamed from: n, reason: collision with root package name */
    public static final LinkedList f11351n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public static final ContactSyncFetcher$snsPermissionNotifyListener$1 f11352o;

    /* renamed from: p, reason: collision with root package name */
    public static final r f11353p;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.story.model.sync.ContactSyncFetcher$snsPermissionNotifyListener$1] */
    static {
        final b0 b0Var = b0.f50648d;
        f11352o = new IListener<SnsPermissionNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.story.model.sync.ContactSyncFetcher$snsPermissionNotifyListener$1
            {
                this.__eventId = 26482458;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsPermissionNotifyEvent event = (SnsPermissionNotifyEvent) iEvent;
                o.g(event, "event");
                v.V(new j(event));
                return false;
            }
        };
        f11353p = l.f11343d;
    }

    public static final void a(o oVar) throws Resources.NotFoundException {
        oVar.getClass();
        Iterator it = f11351n.iterator();
        while (it.hasNext()) {
            SnsStoryHeaderView snsStoryHeaderView = (SnsStoryHeaderView) ((q14.i) it.next());
            snsStoryHeaderView.getClass();
            SnsMethodCalculate.markStartTimeMs("notifyUserListChange", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            snsStoryHeaderView.c(false);
            LinkedList linkedList = (LinkedList) snsStoryHeaderView.f160793f;
            if (linkedList.size() > 0) {
                ((p14.e) ((q14.f) n0.c(q14.f.class))).fa((String) linkedList.get(0), false);
            }
            SnsMethodCalculate.markEndTimeMs("notifyUserListChange", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0316 A[Catch: all -> 0x03f7, TryCatch #0 {, blocks: (B:57:0x01ea, B:58:0x01ee, B:60:0x01f4, B:65:0x023a, B:67:0x0240, B:69:0x0252, B:71:0x025a, B:73:0x0267, B:76:0x027b, B:77:0x0285, B:78:0x028e, B:82:0x02d2, B:83:0x02ee, B:85:0x02fc, B:86:0x02fe, B:90:0x030e, B:92:0x0316, B:94:0x0323, B:99:0x034a, B:103:0x038e, B:97:0x0337, B:98:0x0341, B:87:0x0303, B:89:0x030b), top: B:118:0x01ea, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0333  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(b24.o r22) {
        /*
            Method dump skipped, instructions count: 1024
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b24.o.b(b24.o):void");
    }

    public final boolean c(String str) {
        return (str == null || str.length() == 0) || x8.D0(str, w.f377876t.e());
    }

    public LinkedHashMap d() {
        StringBuilder sb6 = new StringBuilder("getNewReplyList: size ");
        Map userReplyStateMap = f11346f;
        sb6.append(userReplyStateMap.size());
        m2.j("MicroMsg.ContactSyncFetcher", sb6.toString(), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (this) {
            kotlin.jvm.internal.o.f(userReplyStateMap, "userReplyStateMap");
            Iterator it = userReplyStateMap.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                p pVar = (p) entry.getValue();
                new ArrayList();
                pVar.getClass();
                throw null;
            }
        }
        return linkedHashMap;
    }

    public List e() {
        LinkedList linkedList;
        StringBuilder sb6 = new StringBuilder("getUnreadList: size ");
        List displayUnreadUserList = f11348h;
        sb6.append(displayUnreadUserList.size());
        m2.j("MicroMsg.ContactSyncFetcher", sb6.toString(), null);
        kotlin.jvm.internal.o.f(displayUnreadUserList, "displayUnreadUserList");
        synchronized (displayUnreadUserList) {
            linkedList = new LinkedList(displayUnreadUserList);
        }
        return linkedList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r9.equals("notify_story_unread") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if (r9.equals("notify_story_read") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r9.equals("notify_story_invalid") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        if (r9.equals("notify_story_valid") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        if (r9.equals("notify_story_preload") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        r10 = r10.f264845d;
        kotlin.jvm.internal.o.e(r10, "null cannot be cast to non-null type com.tencent.mm.plugin.story.storage.StoryExtInfo");
        r10 = (e24.f) r10;
        r4 = r10.getUserName();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncFetcher", "[StoryExtInfo] onNotifyChange: event " + r9 + ' ' + r4, null);
        r3 = b24.o.f11345e;
        kotlin.jvm.internal.o.f(r3, "userStateMap");
        r3.put(r4, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
    
        if (kotlin.jvm.internal.o.b(r9, "notify_story_preload") != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        ah0.v.K("ContactSyncFetcher_checkContactState", true, b24.g.f11335d);
     */
    @Override // ht4.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNotifyChange(java.lang.String r9, ht4.u0 r10) {
        /*
            r8 = this;
            r0 = 1
            java.lang.String r1 = "ContactSyncFetcher_checkContactState"
            r2 = 0
            java.lang.String r3 = "MicroMsg.ContactSyncFetcher"
            if (r9 == 0) goto L91
            if (r10 == 0) goto L91
            java.lang.Object r4 = r10.f264845d
            boolean r4 = r4 instanceof e24.f
            if (r4 == 0) goto L91
            int r4 = r9.hashCode()
            java.lang.String r5 = "notify_story_preload"
            switch(r4) {
                case -1921532343: goto L43;
                case -533270468: goto L39;
                case 356729399: goto L2f;
                case 398324054: goto L25;
                case 632036207: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L87
        L1b:
            java.lang.String r4 = "notify_story_unread"
            boolean r4 = r9.equals(r4)
            if (r4 != 0) goto L49
            goto L87
        L25:
            java.lang.String r4 = "notify_story_read"
            boolean r4 = r9.equals(r4)
            if (r4 != 0) goto L49
            goto L87
        L2f:
            java.lang.String r4 = "notify_story_invalid"
            boolean r4 = r9.equals(r4)
            if (r4 != 0) goto L49
            goto L87
        L39:
            java.lang.String r4 = "notify_story_valid"
            boolean r4 = r9.equals(r4)
            if (r4 != 0) goto L49
            goto L87
        L43:
            boolean r4 = r9.equals(r5)
            if (r4 == 0) goto L87
        L49:
            java.lang.Object r10 = r10.f264845d
            java.lang.String r4 = "null cannot be cast to non-null type com.tencent.mm.plugin.story.storage.StoryExtInfo"
            kotlin.jvm.internal.o.e(r10, r4)
            e24.f r10 = (e24.f) r10
            java.lang.String r4 = r10.getUserName()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "[StoryExtInfo] onNotifyChange: event "
            r6.<init>(r7)
            r6.append(r9)
            r7 = 32
            r6.append(r7)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r6, r2)
            java.lang.String r2 = "userStateMap"
            java.util.Map r3 = b24.o.f11345e
            kotlin.jvm.internal.o.f(r3, r2)
            r3.put(r4, r10)
            boolean r9 = kotlin.jvm.internal.o.b(r9, r5)
            if (r9 != 0) goto Lb6
            b24.g r9 = b24.g.f11335d
            ah0.v.K(r1, r0, r9)
            goto Lb6
        L87:
            java.lang.String r10 = "[StoryExtInfo] unknown event "
            java.lang.String r9 = r10.concat(r9)
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r2)
            goto Lb6
        L91:
            if (r9 == 0) goto Lb6
            if (r10 == 0) goto Lb6
            java.lang.Object r4 = r10.f264845d
            boolean r4 = r4 instanceof e24.j
            if (r4 == 0) goto Lb6
            java.lang.String r4 = "notify_story_info_delete"
            boolean r4 = kotlin.jvm.internal.o.b(r9, r4)
            if (r4 == 0) goto Lad
            b24.i r9 = new b24.i
            r9.<init>(r10)
            ah0.v.K(r1, r0, r9)
            goto Lb6
        Lad:
            java.lang.String r10 = "[StoryInfo] unknown event "
            java.lang.String r9 = r10.concat(r9)
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r2)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b24.o.onNotifyChange(java.lang.String, ht4.u0):void");
    }
}
