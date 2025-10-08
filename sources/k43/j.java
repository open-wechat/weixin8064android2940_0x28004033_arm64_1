package k43;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class j extends ob3.a {

    /* renamed from: d */
    public final List f286258d;

    /* renamed from: e */
    public final HashSet f286259e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        ArrayList<m> arrayList = new ArrayList();
        this.f286258d = arrayList;
        this.f286259e = new HashSet();
        M3();
        for (m mVar : arrayList) {
            mVar.getClass();
            d05.z.f207384a.a(activity).a(mVar.f286260a);
            this.f286259e.add((l) d05.z.f207384a.a(activity).a(mVar.f286260a));
        }
    }

    public final List I3() {
        return new ArrayList(this.f286259e);
    }

    public final void J3(int i16, Class clz) {
        kotlin.jvm.internal.o.g(clz, "clz");
        this.f286258d.add(new m(clz, i16));
    }

    public final void K3(Class clz) {
        kotlin.jvm.internal.o.g(clz, "clz");
        this.f286258d.add(new m(clz, 0));
    }

    public final void L3(j jVar, ki5.d implKClz) {
        kotlin.jvm.internal.o.g(jVar, "<this>");
        kotlin.jvm.internal.o.g(implKClz, "implKClz");
        jVar.K3(ci5.a.b(implKClz));
    }

    public abstract void M3();

    public final void N3(j jVar, int i16, ki5.d implKClz) {
        kotlin.jvm.internal.o.g(jVar, "<this>");
        kotlin.jvm.internal.o.g(implKClz, "implKClz");
        jVar.J3(i16, ci5.a.b(implKClz));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onActivityResult(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            if (((UIComponent) it.next()).onBackPressed()) {
                return true;
            }
        }
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        super.onBeforeFinish(intent);
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onBeforeFinish(intent);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onBeforeFinishAfterTransition() {
        super.onBeforeFinishAfterTransition();
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onBeforeFinishAfterTransition();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onConfigurationChanged(newConfig);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onCreateAfter(bundle);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onCreateBefore(bundle);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onDestroy();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onEnterAnimationComplete();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onFinished();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onInterceptFinish() {
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            if (((UIComponent) it.next()).onInterceptFinish()) {
                return true;
            }
        }
        return super.onInterceptFinish();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            if (((UIComponent) it.next()).onKeyDown(i16, event)) {
                return true;
            }
        }
        return super.onKeyDown(i16, event);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            if (((UIComponent) it.next()).onKeyUp(i16, event)) {
                return true;
            }
        }
        return super.onKeyUp(i16, event);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onNewIntent(intent);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onPause();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPostDestroyed() {
        super.onPostDestroyed();
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onPostDestroyed();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        super.onPreDestroyed();
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onPreDestroyed();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onRequestPermissionsResult(i16, permissions, grantResults);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onRestoreInstanceState(bundle);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onResume();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onSaveInstanceState(bundle);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onStart();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
        super.onStartActivityForResult(intent, i16, bundle);
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onStartActivityForResult(intent, i16, bundle);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onStop();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onUserVisibleFocused();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onUserVisibleUnFocused();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        for (m mVar : this.f286258d) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            l lVar = (l) d05.z.f207384a.a(activity).a(mVar.f286260a);
            if (lVar.I3() != 0) {
                AppCompatActivity activity2 = getActivity();
                int iI3 = lVar.I3();
                kotlin.jvm.internal.o.g(activity2, "activity");
                if (iI3 != 0) {
                    LayoutInflater.from(activity2).inflate(iI3, (ViewGroup) contentView.findViewById(mVar.f286261b));
                }
            }
        }
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onViewCreated(contentView);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        Iterator it = I3().iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onWindowFocusChanged(z16);
        }
    }
}
