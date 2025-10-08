package e45;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.chatting.t3;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class w extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new ky4.b();
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        if (x.a((ky4.b) O3())) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        LinkedList linkedListM = ((ky4.b) O3()).m();
        if (linkedListM != null) {
            Iterator it = linkedListM.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                sn0.f0 f0Var = sn0.g0.U0;
                ky4.b bVar = (ky4.b) O3();
                i8 i8VarK = f0Var.k(bVar.getString(bVar.f25376d + 1), jLongValue);
                if (i8VarK != null) {
                    arrayList.add(i8VarK);
                }
            }
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d1) d05.z.f207384a.a(activity).a(d1.class)).K3(arrayList, dc.d(action.f428831b), 1);
        return true;
    }

    @Override // i10.i
    public boolean T3() {
        if (x.a((ky4.b) O3())) {
            return false;
        }
        return super.T3();
    }

    @Override // i10.i
    public void U3() {
        rn0.i1 i1Var;
        WeakReference weakReference = t3.f190173a.f190126c;
        if (weakReference == null || (i1Var = (rn0.i1) weakReference.get()) == null) {
            return;
        }
        i1Var.z6(rn0.h1.trans);
    }

    @Override // i10.i
    public void V3(String toUser) throws IllegalAccessException, InstantiationException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        ArrayList<i8> arrayList = new ArrayList();
        LinkedList linkedListM = ((ky4.b) O3()).m();
        if (linkedListM != null) {
            Iterator it = linkedListM.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                sn0.f0 f0Var = sn0.g0.U0;
                ky4.b bVar = (ky4.b) O3();
                i8 i8VarK = f0Var.k(bVar.getString(bVar.f25376d + 1), jLongValue);
                if (i8VarK != null) {
                    arrayList.add(i8VarK);
                }
            }
        }
        for (i8 i8Var : arrayList) {
            AppCompatActivity activity = getActivity();
            ky4.b bVar2 = (ky4.b) O3();
            t3.h(activity, toUser, i8Var, d3.E4(bVar2.getString(bVar2.f25376d + 1)), this.f266185e);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) throws Resources.NotFoundException {
        super.onCreateAfter(bundle);
        String string = getResources().getString(R.string.f46462wk);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        ky4.b bVar = (ky4.b) O3();
        int size = 0;
        if (x.a(bVar)) {
            LinkedList linkedListO = bVar.o();
            if (linkedListO != null) {
                size = linkedListO.size();
            }
        } else {
            LinkedList linkedListM = bVar.m();
            if (linkedListM != null) {
                size = linkedListM.size();
            }
        }
        if (size > 0) {
            string = string + ' ' + getResources().getString(R.string.f48635i25, Integer.valueOf(size));
        }
        ((ky4.b) O3()).p(string);
    }
}
