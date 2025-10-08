package com.tencent.mm.plugin.gamelife.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GameLifeSessionStruct;
import com.tencent.mm.game.report.d;
import com.tencent.mm.game.report.e;
import dw2.y;
import ht4.o0;
import hw2.m;
import hw2.x;
import iw2.i;
import iw2.q;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import jw2.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nw2.a;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import org.json.JSONException;
import pw2.b0;
import pw2.f0;
import pw2.h0;
import pw2.j;
import pw2.j0;
import pw2.m0;
import pw2.n0;
import pw2.t0;
import pw2.v;
import wm.t;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/gamelife/ui/GameLifeConversationUI;", "Lcom/tencent/mm/plugin/gamelife/ui/GameLifeChattingCompatUI;", "Lpw2/t0;", "<init>", "()V", "plugin-gamelife_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class GameLifeConversationUI extends GameLifeChattingCompatUI implements t0 {

    /* renamed from: p */
    public static final /* synthetic */ int f133534p = 0;

    /* renamed from: f */
    public final j f133535f;

    /* renamed from: g */
    public final f0 f133536g;

    /* renamed from: h */
    public final g f133537h;

    /* renamed from: i */
    public boolean f133538i;

    /* renamed from: m */
    public GameLifeLoadingCoverView f133539m;

    /* renamed from: n */
    public GameLifeEmptyCoverView f133540n;

    /* renamed from: o */
    public final g f133541o;

    public GameLifeConversationUI() {
        j jVar = new j();
        this.f133535f = jVar;
        this.f133536g = new f0(this, jVar);
        this.f133537h = h.a(new j0(this));
        this.f133538i = true;
        this.f133541o = h.a(new h0(this));
    }

    public final c K6() {
        return (c) ((n) this.f133541o).getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bi8;
    }

    @Override // com.tencent.mm.plugin.gamelife.ui.GameLifeChattingCompatUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        setMMTitle(R.string.fqb);
        RecyclerView recyclerView = K6().f284446d;
        recyclerView.setLayoutManager((LinearLayoutManager) ((n) this.f133537h).getValue());
        recyclerView.setAdapter(this.f133535f);
        recyclerView.setItemAnimator(null);
        K6().f284447e.setActionCallback(new m0(this));
        GameLifeLoadingCoverView gameLifeLoadingCoverView = new GameLifeLoadingCoverView(this, null, 0, 6, null);
        gameLifeLoadingCoverView.setOnClickListener(new n0(this));
        this.f133539m = gameLifeLoadingCoverView;
        GameLifeEmptyCoverView gameLifeEmptyCoverView = new GameLifeEmptyCoverView(this, null, 0, 6, null);
        gameLifeEmptyCoverView.setVisibility(8);
        this.f133540n = gameLifeEmptyCoverView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = K6().f284445c;
        GameLifeEmptyCoverView gameLifeEmptyCoverView2 = this.f133540n;
        if (gameLifeEmptyCoverView2 == null) {
            o.o("emptyCoverView");
            throw null;
        }
        frameLayout.addView(gameLifeEmptyCoverView2, layoutParams);
        a.f314870a = getIntent().getIntExtra("game_report_from_scene", 0);
        f0 f0Var = this.f133536g;
        j jVar = f0Var.f331273b;
        jVar.f331293d.f331338b = f0Var.f331277f;
        jVar.f331293d.f331339c = new pw2.n(b0.f331260d);
        ((q) f0Var.f331275d).aa(f0Var.f331278g);
        y yVar = (y) bv4.n0.c(y.class);
        o0 o0Var = f0Var.f331279h;
        ((x) yVar).getClass();
        if (o0Var != null) {
            ((cw2.m0) bv4.n0.c(cw2.m0.class)).sa().add(o0Var);
        }
        iw2.o.f274810a.c(0, 15, new v(f0Var));
    }

    @Override // com.tencent.mm.plugin.gamelife.ui.GameLifeChattingCompatUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f0 f0Var = this.f133536g;
        f0Var.f331272a = null;
        ((q) f0Var.f331275d).Ba(f0Var.f331278g);
        y yVar = (y) bv4.n0.c(y.class);
        o0 o0Var = f0Var.f331279h;
        ((x) yVar).getClass();
        if (o0Var != null) {
            ((cw2.m0) bv4.n0.c(cw2.m0.class)).sa().remove(o0Var);
        }
    }

    public void onFinish() {
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            a.f314870a = intent.getIntExtra("game_report_from_scene", 0);
        }
    }

    @Override // com.tencent.mm.plugin.gamelife.ui.GameLifeChattingCompatUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        l lVar;
        int iIntValue;
        int iIntValue2;
        super.onResume();
        f0 f0Var = this.f133536g;
        f0Var.getClass();
        long j16 = a.f314870a;
        GameLifeSessionStruct gameLifeSessionStruct = new GameLifeSessionStruct();
        gameLifeSessionStruct.f55504d = 2L;
        gameLifeSessionStruct.f55505e = 0L;
        gameLifeSessionStruct.f55506f = 0L;
        gameLifeSessionStruct.f55507g = 1L;
        gameLifeSessionStruct.f55508h = j16;
        gameLifeSessionStruct.k();
        GameLifeSessionStruct gameLifeSessionStruct2 = new GameLifeSessionStruct();
        gameLifeSessionStruct2.f55504d = 2L;
        gameLifeSessionStruct2.f55505e = 201L;
        gameLifeSessionStruct2.f55506f = 0L;
        gameLifeSessionStruct2.f55507g = 1L;
        gameLifeSessionStruct2.f55508h = j16;
        gameLifeSessionStruct2.k();
        boolean z16 = false;
        if (f0Var.f331274c) {
            f0Var.f331274c = false;
            return;
        }
        a.f314870a = 301L;
        f0Var.a();
        j jVar = f0Var.f331273b;
        jVar.f331294e.getClass();
        jVar.f331295f.getClass();
        t0 t0Var = f0Var.f331272a;
        if (t0Var != null) {
            t tVar = ((GameLifeConversationUI) t0Var).f133533e;
            if (tVar != null ? ((gx4.l) tVar).f256976n : true) {
                z16 = true;
            }
        }
        if (!z16) {
            return;
        }
        if (t0Var != null) {
            GameLifeConversationUI gameLifeConversationUI = (GameLifeConversationUI) t0Var;
            Integer numValueOf = Integer.valueOf(((LinearLayoutManager) ((n) gameLifeConversationUI.f133537h).getValue()).w());
            Integer numValueOf2 = Integer.valueOf(((LinearLayoutManager) ((n) gameLifeConversationUI.f133537h).getValue()).y());
            lVar = new l(numValueOf, numValueOf2);
            numValueOf.intValue();
            numValueOf2.intValue();
        } else {
            lVar = null;
        }
        if (lVar == null || (iIntValue = ((Number) lVar.f319907d).intValue()) > (iIntValue2 = ((Number) lVar.f319908e).intValue())) {
            return;
        }
        while (true) {
            Object obj = jVar.f331296g.get(iIntValue);
            o.f(obj, "get(...)");
            i iVar = (i) obj;
            boolean zD0 = iVar.D0();
            d dVar = e.f64196a;
            if (zD0) {
                int iV = jVar.v();
                String field_sessionId = iVar.field_sessionId;
                o.f(field_sessionId, "field_sessionId");
                dVar.e(iIntValue + 1, 1L, iV, field_sessionId, 0L, "", 0L, "", iVar.y0(), a.f314870a, (1024 & 1024) != 0 ? null : null);
            } else {
                m mVarGa = ((x) ((y) bv4.n0.c(y.class))).ga(iVar.field_selfUserName);
                if (mVarGa != null) {
                    int iV2 = jVar.v();
                    String field_sessionId2 = iVar.field_sessionId;
                    o.f(field_sessionId2, "field_sessionId");
                    long j17 = mVarGa.field_accountType;
                    String field_selfUserName = iVar.field_selfUserName;
                    o.f(field_selfUserName, "field_selfUserName");
                    m mVar = iVar.F;
                    o.d(mVar);
                    long j18 = mVar.field_accountType;
                    String field_talker = iVar.field_talker;
                    o.f(field_talker, "field_talker");
                    dVar.e(iIntValue + 1, 1L, iV2, field_sessionId2, j17, field_selfUserName, j18, field_talker, iVar.y0(), a.f314870a, (1024 & 1024) != 0 ? null : null);
                }
            }
            if (iIntValue == iIntValue2) {
                return;
            } else {
                iIntValue++;
            }
        }
    }
}
