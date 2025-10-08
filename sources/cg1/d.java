package cg1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes13.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f23572d;

    /* renamed from: e */
    public final /* synthetic */ c f23573e;

    public d(c cVar, int i16) {
        this.f23573e = cVar;
        this.f23572d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f23573e;
        HashSet hashSet = cVar.f23566e;
        int i16 = this.f23572d;
        if (hashSet.contains(Integer.valueOf(i16))) {
            cVar.f23566e.remove(Integer.valueOf(i16));
        } else {
            cVar.f23566e.add(Integer.valueOf(i16));
        }
        cVar.notifyDataSetChanged();
        cVar.f23565d.U6(cVar.f23566e);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
