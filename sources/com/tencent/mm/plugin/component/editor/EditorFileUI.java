package com.tencent.mm.plugin.component.editor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import com.tencent.mm.pluginsdk.ui.tools.i8;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import wq4.cl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class EditorFileUI extends MMActivity {
    public static final long A = ho.c.j();
    public static final /* synthetic */ int B = 0;

    /* renamed from: e, reason: collision with root package name */
    public Button f91037e;

    /* renamed from: f, reason: collision with root package name */
    public Button f91038f;

    /* renamed from: g, reason: collision with root package name */
    public Button f91039g;

    /* renamed from: h, reason: collision with root package name */
    public MMImageView f91040h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f91041i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f91042m;

    /* renamed from: n, reason: collision with root package name */
    public ProgressBar f91043n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f91044o;

    /* renamed from: p, reason: collision with root package name */
    public View f91045p;

    /* renamed from: q, reason: collision with root package name */
    public View f91046q;

    /* renamed from: t, reason: collision with root package name */
    public zk0 f91049t;

    /* renamed from: u, reason: collision with root package name */
    public AbsHandOffFile f91050u;

    /* renamed from: z, reason: collision with root package name */
    public boolean f91055z;

    /* renamed from: r, reason: collision with root package name */
    public w3 f91047r = null;

    /* renamed from: s, reason: collision with root package name */
    public final q3 f91048s = new q3();

    /* renamed from: v, reason: collision with root package name */
    public boolean f91051v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f91052w = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f91053x = false;

    /* renamed from: y, reason: collision with root package name */
    public final e f91054y = new r(this);

    public final int K6() {
        int i16 = this.f91049t.I;
        if (i16 == 15) {
            return 4;
        }
        return i16;
    }

    public final void L6() {
        cl0 cl0Var;
        if (this.f91050u.getFileStatus() != 1) {
            this.f91050u.setFileStatus(1);
            AbsHandOffFile absHandOffFile = this.f91050u;
            String strC = pp1.b.c(this.f91049t);
            if (strC == null) {
                strC = "";
            }
            absHandOffFile.setFullPath(strC);
            ((mx2.i) bv4.n0.c(mx2.i.class)).B9(this.f91050u);
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(this.f91050u);
        }
        if (K6() == 15 && (cl0Var = this.f91049t.F1) != null && !x8.K0(cl0Var.f396531d) && !x8.K0(this.f91049t.F1.f396534g)) {
            this.f91052w = true;
            this.f91040h.setVisibility(8);
            View view = this.f91045p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/component/editor/EditorFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/component/editor/EditorFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f91039g.setVisibility(8);
            this.f91037e.setVisibility(8);
            this.f91038f.setVisibility(8);
            this.f91042m.setVisibility(8);
            String strC2 = pp1.b.c(this.f91049t);
            eo.k.b();
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.oy7);
            this.f91047r = i8.a(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(13);
            viewGroup.addView((View) this.f91047r, 0, layoutParams);
            this.f91047r.setVideoCallback(new w(this));
            eo.k.b();
            if (strC2 != null) {
                this.f91047r.stop();
                this.f91047r.setVideoPath(strC2);
            }
            eo.k.b();
        }
        if (K6() != 15 && K6() != 4) {
            View view2 = this.f91045p;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/EditorFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/EditorFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f91039g.setVisibility(4);
            if (x8.K0(this.f91049t.A)) {
                this.f91037e.setVisibility(8);
            } else {
                this.f91037e.setVisibility(0);
            }
            this.f91038f.setVisibility(0);
            this.f91042m.setVisibility(0);
            return;
        }
        if (this.f91052w) {
            return;
        }
        View view3 = this.f91045p;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/component/editor/EditorFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/component/editor/EditorFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f91039g.setVisibility(8);
        this.f91037e.setVisibility(8);
        this.f91038f.setVisibility(0);
        this.f91038f.setText(R.string.cb9);
        this.f91042m.setVisibility(8);
        O6();
    }

    public final void M6() {
        this.f91039g.setVisibility(8);
        this.f91037e.setVisibility(8);
        this.f91038f.setVisibility(8);
        View view = this.f91045p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/component/editor/EditorFileUI", "initOutOfDateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/component/editor/EditorFileUI", "initOutOfDateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f91042m.setVisibility(0);
        if (this.f91049t.I == 4) {
            this.f91042m.setGravity(17);
            this.f91042m.setText(R.string.cbv);
            return;
        }
        this.f91042m.setGravity(17);
        this.f91042m.setText(R.string.cbu);
        if (this.f91055z) {
            return;
        }
        this.f91055z = true;
    }

    public final void N6() {
        View view = this.f91045p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/component/editor/EditorFileUI", "initWaitDownloadStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/component/editor/EditorFileUI", "initWaitDownloadStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f91038f.setVisibility(8);
        if (x8.K0(this.f91049t.A)) {
            this.f91037e.setVisibility(8);
        } else {
            this.f91037e.setVisibility(0);
        }
        this.f91039g.setVisibility(0);
        this.f91039g.setText(R.string.cb7);
        this.f91042m.setVisibility(8);
    }

    public final void O6() {
        if (this.f91053x) {
            return;
        }
        this.f91053x = true;
        Intent intent = new Intent();
        intent.putExtra("key_detail_fav_path", pp1.b.c(this.f91049t));
        intent.putExtra("key_detail_fav_thumb_path", pp1.b.e(this.f91049t));
        intent.putExtra("key_detail_fav_video_duration", this.f91049t.f416120y);
        intent.putExtra("key_detail_statExtStr", this.f91049t.I1);
        intent.putExtra("key_detail_fav_video_scene_from", 1);
        intent.putExtra("key_detail_msg_uuid", this.f91049t.f416086h2);
        vz1.o1.C0(this, ".ui.detail.FavoriteVideoPlayUI", intent, null);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a5e;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.f.h(this, i16, i17, intent, true, R.string.brq, R.string.brr, 5);
        if (i17 == -1 && i16 == 1001) {
            String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent != null ? intent.getStringExtra("custom_send_text") : null;
            r3 r3VarP = tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null);
            K6();
            x xVar = new x(this, r3VarP);
            if (x8.K0(stringExtra)) {
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).a(new h(this, x8.P1(stringExtra.split(",")), stringExtra2, xVar));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f91049t = new zk0();
        try {
            this.f91049t.parseFrom(getIntent().getByteArrayExtra("data_item_key"));
        } catch (IOException unused) {
        }
        this.f91037e = (Button) findViewById(R.id.l3u);
        this.f91038f = (Button) findViewById(R.id.kio);
        this.f91039g = (Button) findViewById(R.id.f40723d31);
        this.f91040h = (MMImageView) findViewById(R.id.h6y);
        this.f91041i = (TextView) findViewById(R.id.k3s);
        this.f91042m = (TextView) findViewById(R.id.f43513ob5);
        this.f91046q = findViewById(R.id.f40729d40);
        this.f91045p = findViewById(R.id.d3v);
        this.f91043n = (ProgressBar) findViewById(R.id.d3t);
        this.f91044o = (TextView) findViewById(R.id.d3x);
        if (4 == K6()) {
            setMMTitle(R.string.cdy);
        } else if (15 == K6()) {
            setMMTitle(R.string.ccx);
            findViewById(R.id.oy7).setBackgroundResource(R.color.f35550f3);
        } else {
            setMMTitle(R.string.cav);
        }
        if (K6() == 4) {
            this.f91040h.setImageResource(R.raw.app_attach_file_icon_video);
        } else {
            this.f91040h.setImageResource(qo4.w.a(this.f91049t.K));
        }
        this.f91041i.setText(this.f91049t.f416077d);
        setBackBtn(new j(this));
        this.f91038f.setOnClickListener(new k(this));
        String str = this.f91049t.A;
        if (!x8.K0(str)) {
            this.f91037e.setOnClickListener(new l(this, str));
        }
        this.f91039g.setOnClickListener(new m(this));
        this.f91046q.setOnClickListener(new n(this));
        AbsHandOffFile absHandOffFileDa = ((u20.e) ((v20.e) bv4.n0.c(v20.e.class))).da(this.f91049t, null, null, pp1.b.c(null));
        this.f91050u = absHandOffFileDa;
        absHandOffFileDa.setSource(1);
        this.f91050u.setFileStatus(w6.k(pp1.b.c(this.f91049t)) ? 1 : 2);
        ((mx2.i) bv4.n0.c(mx2.i.class)).B9(this.f91050u);
        ((mx2.i) bv4.n0.c(mx2.i.class)).D9(this.f91050u);
        if (K6() != 15 || x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SightForwardEnable"), 0) == 1) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, new u(this));
        } else {
            m2.s("MicroMsg.EditorFileUI", "can not retransmit sight msg", null);
        }
        boolean z16 = x8.K0(this.f91049t.f416107s) || x8.K0(this.f91049t.f416111u);
        boolean z17 = x8.K0(this.f91049t.X1) || x8.K0(this.f91049t.V1);
        if (!z16 && !z17) {
            M6();
        } else if (w6.k(pp1.b.c(this.f91049t))) {
            enableOptionMenu(true);
            L6();
        } else {
            N6();
            enableOptionMenu(false);
        }
        f.f91130d.b(this.f91054y);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        w3 w3Var = this.f91047r;
        if (w3Var != null) {
            w3Var.setVideoCallback(null);
            this.f91047r.stop();
            this.f91047r.onDetach();
        }
        f fVar = f.f91130d;
        fVar.e(this.f91049t.T);
        ((ArrayList) fVar.f91131a).remove(this.f91054y);
        if (this.f91050u != null) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).j8(this.f91050u);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        w3 w3Var = this.f91047r;
        if (w3Var != null) {
            w3Var.stop();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        w3 w3Var = this.f91047r;
        if (w3Var != null) {
            w3Var.start();
        }
    }
}
