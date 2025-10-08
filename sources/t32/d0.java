package t32;

import android.view.View;
import com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.d3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Pattern;
import pp2.i5;

/* loaded from: classes9.dex */
public final class d0 implements wm.q {

    /* renamed from: d */
    public final /* synthetic */ t f360411d;

    /* renamed from: e */
    public final /* synthetic */ View f360412e;

    /* renamed from: f */
    public final /* synthetic */ g0 f360413f;

    public d0(t tVar, View view, g0 g0Var) {
        this.f360411d = tVar;
        this.f360412e = view;
        this.f360413f = g0Var;
    }

    @Override // wm.q
    public void I4() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m2.j("Finder.ConversationOnClickListener", "onChattingUIEnter", null);
        i5 i5Var = (i5) bv4.n0.c(i5.class);
        d3 d3Var = this.f360411d.f360516w1;
        String strH1 = d3Var != null ? d3Var.h1() : null;
        com.tencent.mm.plugin.finder.service.t1 t1Var = (com.tencent.mm.plugin.finder.service.t1) i5Var;
        t1Var.getClass();
        t1Var.fa(strH1, true);
    }

    @Override // wm.q
    public boolean Z2() {
        m2.j("Finder.ConversationOnClickListener", "onChattingUIExit", null);
        jw4.c cVar = new jw4.c(this.f360412e);
        Pattern pattern = ah0.v.f3296a;
        x3.i(cVar, 0L);
        FinderBaseConversationFragment finderBaseConversationFragment = this.f360413f.f360433a;
        if (!(finderBaseConversationFragment instanceof FinderBaseConversationFragment)) {
            return false;
        }
        finderBaseConversationFragment.q0();
        return false;
    }
}
