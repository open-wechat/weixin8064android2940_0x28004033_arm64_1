package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.choosemsgfile.ui.f0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

/* loaded from: classes13.dex */
public class l extends b {

    /* renamed from: d, reason: collision with root package name */
    public d f90163d;

    /* renamed from: e, reason: collision with root package name */
    public final List f90164e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayoutManager f90165f;

    public l(f0 f0Var) {
        super(f0Var);
        this.f90164e = new ArrayList();
    }

    public static go1.b a(l lVar) {
        return lVar.f90147b.X5();
    }

    public void b(boolean z16, String str, String str2) {
        m2.j("MicroMsg.ChooseMsgFileListUIController", "[loadData] isFirst:%s", Boolean.valueOf(z16));
        this.f90147b.O(z16);
        if (z16) {
            ((ArrayList) this.f90164e).clear();
        }
        j1.i();
        j1.e().j(new j(this, str2, z16));
    }
}
