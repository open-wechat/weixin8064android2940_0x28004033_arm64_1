package com.tencent.mm.hellhoundlib.activities;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mm.autogen.events.OnActivityNewIntentEvent;
import com.tencent.mm.autogen.events.OnMoveTaskToBackEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import dl.im;
import dl.xm;
import dv4.b;
import he0.a;
import he0.c;
import iw1.j0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kx1.e;
import kx1.h;
import ux1.o;
import ux1.y;
import wq4.gf4;
import wq4.q96;

/* loaded from: classes14.dex */
public class HellActivity extends Activity {
    private SparseArray<Object> mHellTags;

    public void T2() {
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        a.h().b(this);
        super.finish();
    }

    @Override // android.app.Activity
    public void finishActivity(int i16) {
        a.h().b(this);
        super.finishActivity(i16);
    }

    @Override // android.app.Activity
    public void finishActivityFromChild(Activity activity, int i16) {
        a.h().b(activity);
        super.finishActivityFromChild(activity, i16);
    }

    @Override // android.app.Activity
    public void finishAffinity() {
        a.h().b(this);
        super.finishAffinity();
    }

    @Override // android.app.Activity
    public void finishAndRemoveTask() {
        a.h().b(this);
        super.finishAndRemoveTask();
    }

    public void g5() {
        onBackPressed();
    }

    public Object getHellTag(int i16) {
        SparseArray<Object> sparseArray = this.mHellTags;
        if (sparseArray != null) {
            return sparseArray.get(i16);
        }
        return null;
    }

    @Override // android.app.Activity
    public boolean moveTaskToBack(boolean z16) {
        a aVarH = a.h();
        aVarH.getClass();
        c cVar = aVarH.f260745b;
        if (cVar != null) {
            m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, moveTaskToBack: %s, %d", getClass().getName(), Integer.valueOf(hashCode()));
            h hVar = ((e) cVar).f294460a;
            if (hVar.f294463a != null && b.a(this)) {
                kx1.b bVar = (kx1.b) hVar.f294463a;
                if (bVar.f294457d) {
                    bVar.f294456c.getClass();
                    gf4 gf4Var = new gf4();
                    gf4Var.f399857d = new q96();
                    gf4Var.f399859f = System.currentTimeMillis();
                    gf4Var.f399857d.f408147d = getClass().getCanonicalName();
                    gf4Var.f399857d.f408148e = hashCode();
                    q96 q96Var = gf4Var.f399857d;
                    long j16 = gf4Var.f399859f;
                    q96Var.f408149f = j16;
                    gf4Var.f399858e = z16;
                    y.b(this, j16);
                    o.F = gf4Var.f399857d.f408147d;
                    hx1.e.a().e(102, gf4Var);
                    ay1.c.g().a(this, 2);
                    sx1.e.a(getClass().getCanonicalName(), Integer.valueOf(hashCode()), 1);
                } else {
                    h65.b bVarB = kx1.b.b(this);
                    if (bVarB != null) {
                        String str = (String) bVarB.a(0);
                        ((Integer) bVarB.a(1)).intValue();
                        if (!TextUtils.isEmpty(str)) {
                            lx1.e.d(str, null, 103);
                            bVar.d(str, false);
                        }
                    }
                }
                Iterator it = ((CopyOnWriteArrayList) bVar.f294454a).iterator();
                while (it.hasNext()) {
                    ((j0) it.next()).X(this);
                }
            }
            if (b.a(this)) {
                OnMoveTaskToBackEvent onMoveTaskToBackEvent = new OnMoveTaskToBackEvent();
                xm xmVar = onMoveTaskToBackEvent.f51924g;
                xmVar.f214585a = this;
                xmVar.f214586b = z16;
                xmVar.f214587c = System.currentTimeMillis();
                onMoveTaskToBackEvent.e();
            }
        }
        return super.moveTaskToBack(z16);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a.h().a(this, 0);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        a.h().a(this, 5);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        c cVar;
        super.onNewIntent(intent);
        a aVarH = a.h();
        aVarH.getClass();
        if (he0.b.a(this) && (cVar = aVarH.f260745b) != null) {
            m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, onNewIntent: %s, %d", getClass().getName(), Integer.valueOf(hashCode()));
            h hVar = ((e) cVar).f294460a;
            if (hVar.f294463a != null && b.a(this)) {
                kx1.b bVar = (kx1.b) hVar.f294463a;
                if (bVar.f294457d) {
                    hx1.e.a().e(201, bVar.f294456c.a(intent, this));
                } else {
                    String canonicalName = getClass().getCanonicalName();
                    int iHashCode = hashCode();
                    lx1.e.d(canonicalName, null, 104);
                    kx1.b.c(null, intent, null, canonicalName, iHashCode);
                    jx1.c.d().h(canonicalName, iHashCode, jx1.a.CREATE);
                }
                Iterator it = ((CopyOnWriteArrayList) bVar.f294454a).iterator();
                while (it.hasNext()) {
                    ((j0) it.next()).C(intent, this);
                }
            }
            if (b.a(this)) {
                OnActivityNewIntentEvent onActivityNewIntentEvent = new OnActivityNewIntentEvent();
                im imVar = onActivityNewIntentEvent.f51909g;
                imVar.f213168a = this;
                imVar.f213169b = intent;
                imVar.f213170c = System.currentTimeMillis();
                onActivityNewIntentEvent.e();
            }
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        a.h().a(this, 3);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        a.h().a(this, 6);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        a.h().a(this, 2);
    }

    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        finish();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        a.h().a(this, 4);
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        a.h().a(this, 7);
        super.onUserLeaveHint();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        a aVarH = a.h();
        aVarH.getClass();
        c cVar = aVarH.f260745b;
        if (cVar != null) {
            m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, onWindowFocusChanged: %s, %d", getClass().getName(), Integer.valueOf(hashCode()));
            h hVar = ((e) cVar).f294460a;
            if (hVar.f294463a != null && b.a(this)) {
                Iterator it = ((CopyOnWriteArrayList) ((kx1.b) hVar.f294463a).f294454a).iterator();
                while (it.hasNext()) {
                    ((j0) it.next()).S(this, z16);
                }
            }
        }
        super.onWindowFocusChanged(z16);
    }

    public void pop() {
        finish();
    }

    public void setHellTag(int i16, Object obj) {
        if (this.mHellTags == null) {
            this.mHellTags = new SparseArray<>(2);
        }
        this.mHellTags.put(i16, obj);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivities(Intent[] intentArr, Bundle bundle) {
        c cVar;
        a aVarH = a.h();
        aVarH.getClass();
        if (he0.b.a(this) && (cVar = aVarH.f260745b) != null) {
            m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, startActivities: %s, %d", getClass().getName(), Integer.valueOf(hashCode()));
            h hVar = ((e) cVar).f294460a;
            if (hVar.f294463a != null && b.a(this) && intentArr != null && intentArr.length > 0) {
                ((kx1.b) hVar.f294463a).a(this, intentArr[0]);
            }
            if (intentArr != null && intentArr.length > 0) {
                h.a(hVar, this, intentArr[0]);
            }
        }
        super.startActivities(intentArr, bundle);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) {
        a.h().g(this, intent);
        super.startActivityForResult(intent, i16, bundle);
    }

    @Override // android.app.Activity
    public void startActivityFromFragment(Fragment fragment, Intent intent, int i16, Bundle bundle) {
        a.h().g(this, intent);
        super.startActivityFromFragment(fragment, intent, i16, bundle);
    }

    @Override // android.app.Activity
    public boolean startActivityIfNeeded(Intent intent, int i16, Bundle bundle) {
        a.h().g(this, intent);
        return super.startActivityIfNeeded(intent, i16, bundle);
    }
}
