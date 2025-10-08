package com.tencent.mm.plugin.game.media.preview;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.t2;
import androidx.recyclerview.widget.v1;
import aw2.f;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.media.GameVideoTagContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import je0.c;
import ji1.h0;
import rv2.g4;
import rv2.m;
import rv2.t;
import s63.d;
import tv2.b0;
import tv2.c0;
import tv2.g;
import tv2.h;
import tv2.i;
import tv2.j;
import tv2.k;
import tv2.n;
import tv2.o;
import tv2.s;
import tv2.u0;
import tw4.a;
import yt2.l;

@a(19)
/* loaded from: classes13.dex */
public class GameVideoPreviewUI extends MMActivity {

    /* renamed from: y */
    public static final /* synthetic */ int f131684y = 0;

    /* renamed from: e */
    public Context f131685e;

    /* renamed from: f */
    public RecyclerView f131686f;

    /* renamed from: g */
    public c0 f131687g;

    /* renamed from: h */
    public TextView f131688h;

    /* renamed from: i */
    public TextView f131689i;

    /* renamed from: m */
    public GameVideoTagContainer f131690m;

    /* renamed from: n */
    public View f131691n;

    /* renamed from: o */
    public View f131692o;

    /* renamed from: p */
    public View f131693p;

    /* renamed from: q */
    public View f131694q;

    /* renamed from: t */
    public u0 f131697t;

    /* renamed from: r */
    public int f131695r = 0;

    /* renamed from: s */
    public int f131696s = 0;

    /* renamed from: u */
    public boolean f131698u = true;

    /* renamed from: v */
    public boolean f131699v = false;

    /* renamed from: w */
    public int f131700w = 0;

    /* renamed from: x */
    public final t2 f131701x = new h(this);

    public static void K6(GameVideoPreviewUI gameVideoPreviewUI, l lVar) {
        if (lVar == null) {
            gameVideoPreviewUI.getClass();
            return;
        }
        gameVideoPreviewUI.f131688h.setText(lVar.f439446m);
        gameVideoPreviewUI.f131689i.setText(lVar.f439453t);
        if (lVar.f439440d) {
            gameVideoPreviewUI.f131690m.setVisibility(8);
            View view = gameVideoPreviewUI.f131691n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "resetBottomView", "(Lcom/tencent/mm/plugin/game/autogen/ugc/GameVideoItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "resetBottomView", "(Lcom/tencent/mm/plugin/game/autogen/ugc/GameVideoItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            gameVideoPreviewUI.f131690m.setData(lVar.f439448o);
            View view2 = gameVideoPreviewUI.f131691n;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "resetBottomView", "(Lcom/tencent/mm/plugin/game/autogen/ugc/GameVideoItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "resetBottomView", "(Lcom/tencent/mm/plugin/game/autogen/ugc/GameVideoItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int i16 = gameVideoPreviewUI.f131695r + 1;
        if (i16 > 100) {
            i16 = 100;
        }
        com.tencent.mm.game.report.l.f(gameVideoPreviewUI, 87, 8768, i16, 1, lVar.f439452s, gameVideoPreviewUI.f131700w, vd0.a.a(gameVideoPreviewUI.f131696s, gameVideoPreviewUI.O6(lVar)));
    }

    public static void L6(GameVideoPreviewUI gameVideoPreviewUI, int i16) {
        if (i16 < gameVideoPreviewUI.f131687g.getItemCount() - 2 || !gameVideoPreviewUI.f131698u) {
            return;
        }
        m2.j("MicroMsg.Haowan.GameVideoPreviewUI", "pull next page", null);
        i iVar = new i(gameVideoPreviewUI);
        t tVar = t.f349950p;
        if (tVar == null) {
            iVar.a(null, false);
        } else {
            tVar.d(new m(iVar));
        }
    }

    public static Bundle M6(GameVideoPreviewUI gameVideoPreviewUI, int i16) {
        gameVideoPreviewUI.getClass();
        Bundle bundle = new Bundle();
        GameVideoView gameVideoViewN6 = gameVideoPreviewUI.N6(i16);
        if (gameVideoViewN6 != null) {
            bundle.putString("key_video_cache_path", gameVideoViewN6.getFilePath());
            bundle.putString("key_video_media_id", gameVideoViewN6.getMediaId());
        }
        return bundle;
    }

    public final GameVideoView N6(int i16) {
        h3 h3VarO0 = this.f131686f.o0(i16);
        if (h3VarO0 instanceof b0) {
            return ((b0) h3VarO0).f367224e;
        }
        return null;
    }

    public final Map O6(l lVar) {
        HashMap map = new HashMap();
        if (lVar == null) {
            return map;
        }
        map.put("videoid", lVar.f439457x);
        map.put("origtime", Long.valueOf(lVar.f439450q));
        map.put("origsize", Long.valueOf(lVar.f439451r));
        return map;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bi1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 19722) {
            if (intent != null && i17 == -1) {
                l lVarV = this.f131687g.v(this.f131695r);
                if (lVarV != null) {
                    intent.putExtra("key_game_video_appid", lVarV.f439452s);
                    intent.putExtra("key_game_video_appname", lVarV.f439453t);
                }
                setResult(i17, intent);
                finish();
                return;
            }
            GameVideoView gameVideoViewN6 = N6(this.f131695r);
            if (gameVideoViewN6 != null) {
                g gVar = gameVideoViewN6.f131716u;
                if (gVar != null) {
                    gVar.f367246f = true;
                }
                h3 h3VarO0 = this.f131686f.o0(this.f131695r);
                ImageView imageView = h3VarO0 instanceof b0 ? ((b0) h3VarO0).f367225f : null;
                if (imageView != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    imageView.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(imageView, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f131694q.getVisibility() != 0) {
            super.onBackPressed();
            com.tencent.mm.game.report.l.c(this, 87, 8768, 0, 4, this.f131700w, vd0.a.a(this.f131696s, null));
            finish();
            return;
        }
        View view = this.f131694q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onBackPressed", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onBackPressed", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f131697t.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(2097280);
        getWindow().setFlags(201327616, 201327616);
        ((e50.i) ((f50.l) n0.c(f50.l.class))).getClass();
        d.f352260a = true;
        getWindow().setFormat(-3);
        this.f131685e = this;
        this.f131688h = (TextView) findViewById(R.id.odf);
        this.f131689i = (TextView) findViewById(R.id.k3s);
        this.f131690m = (GameVideoTagContainer) findViewById(R.id.p0j);
        this.f131691n = findViewById(R.id.bzw);
        this.f131692o = findViewById(R.id.mt0);
        this.f131693p = findViewById(R.id.c9z);
        this.f131694q = findViewById(R.id.imn);
        this.f131697t = new u0(this.f131685e, this.f131694q);
        this.f131686f = (RecyclerView) findViewById(R.id.gpj);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.Q(0);
        this.f131686f.setLayoutManager(linearLayoutManager);
        new v1().b(this.f131686f);
        this.f131686f.f(this.f131701x);
        this.f131699v = getIntent().getBooleanExtra("game_straight_to_publish", false);
        this.f131700w = getIntent().getIntExtra("game_haowan_source_scene_id", 0);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("game_video_list");
        this.f131695r = getIntent().getIntExtra("game_video_list_current_index", 0);
        LinkedList linkedList = new LinkedList();
        if (!x8.M0(byteArrayExtra)) {
            yt2.m mVar = new yt2.m();
            try {
                mVar.parseFrom(byteArrayExtra);
            } catch (IOException unused) {
            }
            linkedList.addAll(mVar.f439460d);
        }
        this.f131686f.getViewTreeObserver().addOnGlobalLayoutListener(new j(this, linkedList));
        findViewById(R.id.c9z).setOnClickListener(new k(this));
        this.f131691n.setOnClickListener(new tv2.m(this));
        this.f131692o.setOnClickListener(new n(this));
        findViewById(R.id.gph).setOnClickListener(new o(this));
        if (((g4) getIntent().getSerializableExtra("game_video_preview_source")) == g4.FROM_PUBLISH_GALLERY) {
            this.f131696s = 7;
            View view = this.f131692o;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f131693p;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            this.f131696s = 6;
            View view3 = this.f131692o;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f131693p;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.game.report.l.c(this, 87, 8768, 0, 1, this.f131700w, vd0.a.a(this.f131696s, null));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f131686f.U0(this.f131701x);
        GameVideoView gameVideoViewN6 = N6(this.f131695r);
        if (gameVideoViewN6 != null) {
            gameVideoViewN6.c();
        }
        this.f131697t.b();
        f.l().postToWorker(new s(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        GameVideoView gameVideoViewN6 = N6(this.f131695r);
        if (gameVideoViewN6 != null) {
            gameVideoViewN6.e();
        }
        h0.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        GameVideoView gameVideoViewN6 = N6(this.f131695r);
        if (gameVideoViewN6 != null) {
            gameVideoViewN6.g();
        }
        h0.a(true, true, true);
    }
}
