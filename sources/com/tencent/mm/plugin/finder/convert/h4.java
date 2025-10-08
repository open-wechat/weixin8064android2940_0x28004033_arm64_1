package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class h4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.p f97920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i4 f97921e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97922f;

    public h4(sf2.p pVar, i4 i4Var, c75.s0 s0Var) {
        this.f97920d = pVar;
        this.f97921e = i4Var;
        this.f97922f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentFailedNotifyConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.storage.l lVarQc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).qc();
        sf2.p pVar = this.f97920d;
        long j16 = pVar.f355512d;
        lVarQc.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionStorage", "markUnsentCommentsCanRemove " + j16, null);
        com.tencent.mm.plugin.finder.storage.l lVarQc2 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).qc();
        String str = lVarQc2.f119952e + " WHERE actionType = 1 and feedId = " + j16 + " and state = -1 ORDER BY postTime DESC";
        Cursor cursorA = lVarQc2.f119951d.a(str, null, 2);
        LinkedList<ld0> linkedList = new LinkedList();
        try {
            if (cursorA.moveToFirst()) {
                do {
                    ld0 ld0Var = new ld0();
                    ld0Var.convertFrom(cursorA);
                    linkedList.add(ld0Var);
                } while (cursorA.moveToNext());
            }
            ai5.b.a(cursorA, null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionStorage", "getAllFailedCommentsByFeedId " + j16 + ' ' + str + " listsize:" + linkedList, null);
            for (ld0 ld0Var2 : linkedList) {
                ld0Var2.field_canRemove = 1;
                lVarQc.S0(ld0Var2.field_localCommentId, ld0Var2, true);
            }
            pVar.f355514f = 1;
            long j17 = pVar.f355512d;
            String str2 = pVar.f355513e;
            this.f97921e.getClass();
            c75.s0 s0Var = this.f97922f;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            new g32.w3(j17, str2, 5, 2, "", true, null, null, 0L, null, false, false, null, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null).j().s(new g4(s0Var, j17));
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentFailedNotifyConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } finally {
        }
    }
}
