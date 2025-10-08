package com.tencent.mm.ui.chatting;

import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.IChattingUIProxy;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class ChattingUIProxy implements IChattingUIProxy {

    /* renamed from: a */
    public final BaseChattingUIFragment f186650a;

    /* renamed from: b */
    public final MMFragmentActivity f186651b;

    /* renamed from: c */
    public boolean f186652c = false;

    /* renamed from: d */
    public int f186653d = -1;

    public ChattingUIProxy(MMFragmentActivity mMFragmentActivity, BaseChattingUIFragment baseChattingUIFragment) {
        this.f186650a = baseChattingUIFragment;
        this.f186651b = mMFragmentActivity;
    }

    @Override // com.tencent.mm.ui.IChattingUIProxy
    public void onEnterBegin() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIProxy", "[onEnterBegin]", null);
        BaseChattingUIFragment baseChattingUIFragment = this.f186650a;
        baseChattingUIFragment.X();
        if (baseChattingUIFragment.isCurrentActivity || baseChattingUIFragment.f186528i) {
            baseChattingUIFragment.q0();
        }
        baseChattingUIFragment.q0();
        baseChattingUIFragment.S();
        if (this.f186653d == -1 || !(this.f186651b instanceof MMActivity)) {
            return;
        }
        baseChattingUIFragment.getController().H0(this.f186653d);
    }

    @Override // com.tencent.mm.ui.IChattingUIProxy
    public void onEnterEnd() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIProxy", "[onEnterEnd]", null);
        BaseChattingUIFragment baseChattingUIFragment = this.f186650a;
        if (baseChattingUIFragment.o0(256)) {
            baseChattingUIFragment.P();
            baseChattingUIFragment.r0();
        }
    }

    @Override // com.tencent.mm.ui.IChattingUIProxy
    public void onExitBegin() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIProxy", "[onExitBegin]", null);
        BaseChattingUIFragment baseChattingUIFragment = this.f186650a;
        if (!baseChattingUIFragment.n0()) {
            baseChattingUIFragment.s0();
        }
        if (this.f186651b instanceof MMActivity) {
            this.f186653d = baseChattingUIFragment.getController().f199262t0;
        }
    }

    @Override // com.tencent.mm.ui.IChattingUIProxy
    public void onExitEnd() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIProxy", "[onExitEnd]", null);
        BaseChattingUIFragment baseChattingUIFragment = this.f186650a;
        baseChattingUIFragment.O();
        baseChattingUIFragment.T();
        baseChattingUIFragment.U(512, new i1(baseChattingUIFragment));
        baseChattingUIFragment.Y();
        baseChattingUIFragment.t0();
        baseChattingUIFragment.t0();
    }

    @Override // com.tencent.mm.ui.IChattingUIProxy
    public void onInit(int i16, boolean z16) {
        boolean z17;
        if (z16) {
            wa.a().f193275a = 4;
        }
        this.f186652c = true;
        BaseChattingUIFragment baseChattingUIFragment = this.f186650a;
        baseChattingUIFragment.f186528i = true;
        MMFragmentActivity mMFragmentActivity = this.f186651b;
        List<Fragment> fragments = mMFragmentActivity.getSupportFragmentManager().getFragments();
        if (fragments == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIProxy", "fragments is null", null);
        } else if (fragments.size() >= 5) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUIProxy", "fragments more than 5! %s", Integer.valueOf(fragments.size()));
            Iterator<Fragment> it = fragments.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof ChattingUIFragment) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUIProxy", "fragments more than 5 and find a ChattingUIFragment!!", null);
                    z17 = false;
                    break;
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIProxy", "fragments size %s", Integer.valueOf(fragments.size()));
        }
        z17 = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIProxy", "[onInit] isPreload\uff1a%s ok:%s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (z17) {
            androidx.fragment.app.i2 i2VarBeginTransaction = mMFragmentActivity.getSupportFragmentManager().beginTransaction();
            i2VarBeginTransaction.h(i16, baseChattingUIFragment, null, 1);
            i2VarBeginTransaction.e();
            mMFragmentActivity.getSupportFragmentManager().executePendingTransactions();
        } else {
            androidx.fragment.app.i2 i2VarBeginTransaction2 = mMFragmentActivity.getSupportFragmentManager().beginTransaction();
            i2VarBeginTransaction2.k(i16, baseChattingUIFragment, null);
            i2VarBeginTransaction2.g();
        }
        if (z16) {
            onExitBegin();
            onExitEnd();
        }
        baseChattingUIFragment.f186528i = false;
    }
}
