package nj4;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.dg4;
import wq4.gx6;
import wq4.r30;
import wq4.yf4;

/* loaded from: classes6.dex */
public final class x extends h93.h {

    /* renamed from: d */
    public static final LinkedList f311913d = new LinkedList();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // h93.h
    public void B3(Object obj) {
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(animateData, "animateData");
        gx6 gx6Var = new gx6();
        try {
            gx6Var.parseFrom(info.field_data);
        } catch (Exception unused) {
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", gx6Var.getString(1));
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, gx6Var.getString(4));
        intent.putExtra("KMutilTaskInfo", info);
        intent.putExtra("webview_bg_color_rsID", R.color.transparent);
        r30 r30Var = new r30();
        r30Var.set(3, com.tencent.mm.app.z.f51272c);
        r30Var.set(0, animateData);
        if (view != null) {
            z80.e eVar = (z80.e) n0.c(z80.e.class);
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            dg4 dg4Var = (dg4) ((y80.e) eVar).aa(context, 5);
            r30Var.set(1, dg4Var != null ? dg4Var.getString(0) : null);
        }
        intent.putExtra("key_multi_task_common_info", r30Var.toByteArray());
        intent.putExtra("float_ball_key", info.field_id);
        m2.j("MicroMsg.LuggageWebMultiTaskUIC", "onMultiTaskItemClick, id = " + info.field_id, null);
        oq4.l.j(getActivity(), "webview", ".ui.tools.WebViewUI", intent, null);
        tw4.f.f(getActivity());
    }

    @Override // h93.h
    public void D3(MultiTaskInfo obj, int i16) {
        kotlin.jvm.internal.o.g(obj, "obj");
        Iterator it = f311913d.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        zq.g.b(w.class, new v(obj));
    }

    @Override // h93.h
    public void F3() {
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 2 || i16 == 26;
    }

    @Override // h93.h
    public void G3() {
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260155e;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return super.getLayoutId();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        getRootView().findViewById(super.getLayoutId());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRestoreInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
