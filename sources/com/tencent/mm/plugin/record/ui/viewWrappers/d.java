package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.ui.widget.dialog.i1;
import dl.dq;
import java.util.HashMap;
import tw4.g4;
import tw4.o4;
import w80.g2;

/* loaded from: classes13.dex */
public class d implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f146288d;

    public d(i iVar) {
        this.f146288d = iVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent;
        g4Var.clear();
        i iVar = this.f146288d;
        iVar.f146299i.f146320c.o(null);
        if (iVar.f146297g.O1 == 0) {
            if (iVar.f146296f.y0()) {
                g4Var.f(2, iVar.f146294d.getString(R.string.ccw));
            }
            if (iVar.f146296f.D0()) {
                g4Var.f(1, iVar.f146294d.getString(R.string.cbx));
            }
            g4Var.f(3, iVar.f146294d.getString(R.string.ccr));
            l lVar = (l) ((HashMap) iVar.f146299i.f146322e).get(iVar.f146298h);
            if (lVar == null || (recogQBarOfImageFileResultEvent = lVar.f146316a) == null) {
                RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
                long jCurrentTimeMillis = System.currentTimeMillis();
                dq dqVar = recogQBarOfImageFileEvent.f52008g;
                dqVar.f212627a = jCurrentTimeMillis;
                dqVar.f212628b = iVar.f146298h;
                recogQBarOfImageFileEvent.e();
                return;
            }
            i6 i6Var = i6.f181266a;
            i6Var.d(recogQBarOfImageFileResultEvent);
            m mVar = iVar.f146299i;
            i1 i1Var = mVar.f146320c;
            Context context = iVar.f146294d;
            mVar.getClass();
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent2 = lVar.f146316a;
            String strD = i6Var.d(recogQBarOfImageFileResultEvent2);
            int iB = i6Var.b(recogQBarOfImageFileResultEvent2);
            j jVar = new j(mVar, recogQBarOfImageFileResultEvent2, context, strD, iB, i6Var.c(recogQBarOfImageFileResultEvent2));
            boolean z16 = lVar.f146317b;
            g2 g2Var = mVar.f146323f;
            if (!z16) {
                lVar.f146317b = true;
                ((ScanCodeSheetItemLogic) g2Var).h(iB, strD);
            }
            i1Var.o(((ScanCodeSheetItemLogic) g2Var).b(jVar, iB, strD, 5));
        }
    }
}
