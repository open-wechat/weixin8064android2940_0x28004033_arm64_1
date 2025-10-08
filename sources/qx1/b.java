package qx1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f340846a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f340847b;

    /* renamed from: c, reason: collision with root package name */
    public final Field f340848c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f340849d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f340850e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f340851f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f340852g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f340853h;

    public b() {
        m2.s("HABBYGE-MALI.FinderFeedParamsCatcher", "FinderFeedParamsCatcher", null);
        try {
            Field declaredField = WxRecyclerAdapter.class.getDeclaredField("data");
            this.f340847b = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = BaseFinderFeed.class.getDeclaredField("feedObject");
            this.f340848c = declaredField2;
            declaredField2.setAccessible(true);
            Method declaredMethod = FeedData.class.getDeclaredMethod("getId", new Class[0]);
            this.f340849d = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = FeedData.class.getDeclaredMethod("getUserName", new Class[0]);
            this.f340850e = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = FeedData.class.getDeclaredMethod("getNickName", new Class[0]);
            this.f340851f = declaredMethod3;
            declaredMethod3.setAccessible(true);
            Method declaredMethod4 = FeedData.class.getDeclaredMethod("getLikeCount", new Class[0]);
            this.f340852g = declaredMethod4;
            declaredMethod4.setAccessible(true);
            Method declaredMethod5 = FeedData.class.getDeclaredMethod("getCommentCount", new Class[0]);
            this.f340853h = declaredMethod5;
            declaredMethod5.setAccessible(true);
        } catch (Throwable th6) {
            m2.n("HABBYGE-MALI.FinderFeedParamsCatcher", th6, "reflect crash: %s", th6.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        throw null;
     */
    @Override // qx1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(android.view.View r4, int r5) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            r3 = this;
            java.lang.ref.WeakReference r4 = r3.f340846a
            r0 = 0
            if (r4 != 0) goto L6
            return r0
        L6:
            java.lang.Object r4 = r4.get()
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            if (r4 != 0) goto Lf
            return r0
        Lf:
            androidx.recyclerview.widget.c2 r4 = r4.getAdapter()
            java.lang.String r1 = "HABBYGE-MALI.FinderFeedParamsCatcher"
            if (r4 != 0) goto L1d
            java.lang.String r4 = "getFeedUserName, RecyclerView.Adapter == NULL !?"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r4, r0)
            return r0
        L1d:
            java.lang.reflect.Field r2 = r3.f340847b     // Catch: java.lang.Exception -> L41
            java.lang.Object r4 = r2.get(r4)     // Catch: java.lang.Exception -> L41
            if (r4 != 0) goto L26
            return r0
        L26:
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch: java.lang.Exception -> L41
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Exception -> L41
            if (r4 != 0) goto L2f
            return r0
        L2f:
            java.lang.reflect.Field r5 = r3.f340848c     // Catch: java.lang.Exception -> L41
            java.lang.Object r4 = r5.get(r4)     // Catch: java.lang.Exception -> L41
            java.lang.reflect.Method r5 = r3.f340850e     // Catch: java.lang.Exception -> L41
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L41
            java.lang.Object r4 = r5.invoke(r4, r2)     // Catch: java.lang.Exception -> L41
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L41
            return r4
        L41:
            throw r0     // Catch: java.lang.Exception -> L42
        L42:
            r4 = move-exception
            java.lang.String r5 = r4.getMessage()
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r2 = "getFeedUserName crash-1: %s"
            com.tencent.mm.sdk.platformtools.m2.n(r1, r4, r2, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qx1.b.a(android.view.View, int):java.lang.String");
    }

    @Override // qx1.c
    public int b(View view, PInt pInt) {
        return 0;
    }

    @Override // qx1.c
    public boolean c(View view, int i16) {
        return false;
    }

    @Override // qx1.c
    public String d(int i16) {
        return null;
    }

    @Override // qx1.c
    public String e(View view, int i16) throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        WeakReference weakReference = this.f340846a;
        if (weakReference == null) {
            m2.e("HABBYGE-MALI.FinderFeedParamsCatcher", "getFeedId, mRecyclerView == NULL !?", null);
            return null;
        }
        RecyclerView recyclerView = (RecyclerView) weakReference.get();
        if (recyclerView == null) {
            return null;
        }
        c2 adapter = recyclerView.getAdapter();
        if (adapter == null) {
            m2.e("HABBYGE-MALI.FinderFeedParamsCatcher", "getFeedId, RecyclerView.Adapter == NULL !?", null);
            return null;
        }
        try {
            try {
                throw null;
            } catch (Exception unused) {
                Object obj2 = this.f340847b.get(adapter);
                if (obj2 == null) {
                    return null;
                }
                ArrayList arrayList = (ArrayList) obj2;
                if (!arrayList.isEmpty() && i16 > -1 && i16 < arrayList.size() && (obj = arrayList.get(i16)) != null) {
                    return fx1.b.s(((Long) this.f340849d.invoke(this.f340848c.get(obj), new Object[0])).longValue());
                }
                return null;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        throw null;
     */
    @Override // qx1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String f(android.view.View r4, int r5) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            r3 = this;
            java.lang.ref.WeakReference r4 = r3.f340846a
            r0 = 0
            if (r4 != 0) goto L6
            return r0
        L6:
            java.lang.Object r4 = r4.get()
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            if (r4 != 0) goto Lf
            return r0
        Lf:
            androidx.recyclerview.widget.c2 r4 = r4.getAdapter()
            java.lang.String r1 = "HABBYGE-MALI.FinderFeedParamsCatcher"
            if (r4 != 0) goto L1d
            java.lang.String r4 = "getFeedUserName, RecyclerView.Adapter == NULL !?"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r4, r0)
            return r0
        L1d:
            java.lang.reflect.Field r2 = r3.f340847b     // Catch: java.lang.Exception -> L41
            java.lang.Object r4 = r2.get(r4)     // Catch: java.lang.Exception -> L41
            if (r4 != 0) goto L26
            return r0
        L26:
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch: java.lang.Exception -> L41
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Exception -> L41
            if (r4 != 0) goto L2f
            return r0
        L2f:
            java.lang.reflect.Field r5 = r3.f340848c     // Catch: java.lang.Exception -> L41
            java.lang.Object r4 = r5.get(r4)     // Catch: java.lang.Exception -> L41
            java.lang.reflect.Method r5 = r3.f340851f     // Catch: java.lang.Exception -> L41
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L41
            java.lang.Object r4 = r5.invoke(r4, r2)     // Catch: java.lang.Exception -> L41
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L41
            return r4
        L41:
            throw r0     // Catch: java.lang.Exception -> L42
        L42:
            r4 = move-exception
            java.lang.String r5 = r4.getMessage()
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r2 = "getFeedNickName crash-1: %s"
            com.tencent.mm.sdk.platformtools.m2.n(r1, r4, r2, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qx1.b.f(android.view.View, int):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        throw null;
     */
    @Override // qx1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(android.view.View r5, com.tencent.mm.pointers.PInt r6, com.tencent.mm.pointers.PInt r7, int r8) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            r4 = this;
            r5 = 0
            r6.value = r5
            r7.value = r5
            java.lang.ref.WeakReference r0 = r4.f340846a
            if (r0 != 0) goto La
            return
        La:
            java.lang.Object r0 = r0.get()
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            if (r0 != 0) goto L13
            return
        L13:
            androidx.recyclerview.widget.c2 r0 = r0.getAdapter()
            r1 = 0
            java.lang.String r2 = "HABBYGE-MALI.FinderFeedParamsCatcher"
            if (r0 != 0) goto L22
            java.lang.String r5 = "getFeedInfo, RecyclerView.Adapter==NULL !!"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r5, r1)
            return
        L22:
            java.lang.reflect.Field r3 = r4.f340847b     // Catch: java.lang.Exception -> L5b
            java.lang.Object r0 = r3.get(r0)     // Catch: java.lang.Exception -> L5b
            if (r0 != 0) goto L2b
            return
        L2b:
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Exception -> L5b
            java.lang.Object r8 = r0.get(r8)     // Catch: java.lang.Exception -> L5b
            if (r8 != 0) goto L34
            return
        L34:
            java.lang.reflect.Field r0 = r4.f340848c     // Catch: java.lang.Exception -> L5b
            java.lang.Object r8 = r0.get(r8)     // Catch: java.lang.Exception -> L5b
            java.lang.reflect.Method r0 = r4.f340852g     // Catch: java.lang.Exception -> L5b
            java.lang.Object[] r3 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L5b
            java.lang.Object r0 = r0.invoke(r8, r3)     // Catch: java.lang.Exception -> L5b
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L5b
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L5b
            r6.value = r0     // Catch: java.lang.Exception -> L5b
            java.lang.reflect.Method r6 = r4.f340853h     // Catch: java.lang.Exception -> L5b
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L5b
            java.lang.Object r5 = r6.invoke(r8, r5)     // Catch: java.lang.Exception -> L5b
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Exception -> L5b
            int r5 = r5.intValue()     // Catch: java.lang.Exception -> L5b
            r7.value = r5     // Catch: java.lang.Exception -> L5b
            goto L6a
        L5b:
            throw r1     // Catch: java.lang.Exception -> L5c
        L5c:
            r5 = move-exception
            java.lang.String r6 = r5.getMessage()
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "getFeedInfo crash-1: %s"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r5, r7, r6)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qx1.b.g(android.view.View, com.tencent.mm.pointers.PInt, com.tencent.mm.pointers.PInt, int):void");
    }

    @Override // qx1.c
    public void setRecyclerView(RecyclerView recyclerView) {
        this.f340846a = new WeakReference(recyclerView);
    }
}
