package cg1;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import com.tencent.mm.ui.widget.dialog.k2;
import com.tencent.mm.ui.widget.dialog.m2;
import com.tencent.mm.ui.widget.dialog.t2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes13.dex */
public class g extends k2 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BackupMoveChooseUI f23595e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(BackupMoveChooseUI backupMoveChooseUI, String[] strArr, int i16) {
        super(strArr, i16);
        this.f23595e = backupMoveChooseUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public CharSequence b(int i16) {
        if (i16 == 2) {
            return this.f23595e.A;
        }
        return null;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public boolean d(int i16) {
        View view;
        final BackupMoveChooseUI backupMoveChooseUI = this.f23595e;
        if (i16 == 0) {
            BackupMoveChooseUI backupMoveChooseUI2 = this.f23595e;
            backupMoveChooseUI2.X6(0, 0L, 0L, backupMoveChooseUI2.f87004w);
        } else if (i16 == 1) {
            this.f23595e.X6(1, System.currentTimeMillis() - 7862400000L, System.currentTimeMillis(), backupMoveChooseUI.f87004w);
        } else if (i16 == 2) {
            final v1 v1Var = new v1(backupMoveChooseUI.getContext());
            View viewInflate = LayoutInflater.from(backupMoveChooseUI.getContext()).inflate(R.layout.f44268jc, (ViewGroup) null);
            viewInflate.findViewById(R.id.f40426bz2).setOnClickListener(new View.OnClickListener() { // from class: cg1.f$$c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i17 = BackupMoveChooseUI.L;
                    Object obj = new Object();
                    ArrayList arrayList = new ArrayList();
                    v1 v1Var2 = v1Var;
                    arrayList.add(v1Var2);
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
                    v1Var2.o();
                    ie0.a.h(new Object(), "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            backupMoveChooseUI.F = viewInflate.findViewById(R.id.abp);
            backupMoveChooseUI.f87001t = (TextView) viewInflate.findViewById(R.id.abk);
            backupMoveChooseUI.F.setOnClickListener(new View.OnClickListener() { // from class: cg1.f$$d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i17 = BackupMoveChooseUI.L;
                    BackupMoveChooseUI backupMoveChooseUI3 = backupMoveChooseUI;
                    backupMoveChooseUI3.getClass();
                    ArrayList arrayList = new ArrayList();
                    v1 v1Var2 = v1Var;
                    arrayList.add(v1Var2);
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", backupMoveChooseUI3, array);
                    long j16 = backupMoveChooseUI3.B;
                    long j17 = backupMoveChooseUI3.C;
                    if (j16 >= j17) {
                        backupMoveChooseUI3.f87001t.setVisibility(0);
                        ie0.a.h(backupMoveChooseUI3, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    }
                    backupMoveChooseUI3.X6(1, j16, j17, backupMoveChooseUI3.f87004w);
                    v1Var2.o();
                    StringBuilder sb6 = new StringBuilder();
                    SimpleDateFormat simpleDateFormat = backupMoveChooseUI3.f87007z;
                    sb6.append(simpleDateFormat.format(new Date(backupMoveChooseUI3.f87005x)));
                    sb6.append("~");
                    sb6.append(simpleDateFormat.format(new Date(backupMoveChooseUI3.f87006y)));
                    backupMoveChooseUI3.A = sb6.toString();
                    m2 m2Var = backupMoveChooseUI3.I;
                    t2 t2Var = m2Var.f198515a;
                    if (t2Var != null) {
                        t2Var.a(m2Var);
                    }
                    ie0.a.h(backupMoveChooseUI3, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            backupMoveChooseUI.F.setEnabled(false);
            backupMoveChooseUI.D = (TextView) viewInflate.findViewById(R.id.abm);
            backupMoveChooseUI.E = (TextView) viewInflate.findViewById(R.id.ab8);
            long j16 = backupMoveChooseUI.B;
            if (j16 > 0) {
                backupMoveChooseUI.Z6(backupMoveChooseUI.D, j16);
            }
            long j17 = backupMoveChooseUI.C;
            if (j17 > 0) {
                backupMoveChooseUI.Z6(backupMoveChooseUI.E, j17);
            }
            if (backupMoveChooseUI.C != 0 && backupMoveChooseUI.B != 0 && (view = backupMoveChooseUI.F) != null) {
                view.setEnabled(true);
            }
            backupMoveChooseUI.D.setOnClickListener(new View.OnClickListener() { // from class: cg1.f$$e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws Resources.NotFoundException {
                    int i17 = BackupMoveChooseUI.L;
                    BackupMoveChooseUI backupMoveChooseUI3 = backupMoveChooseUI;
                    backupMoveChooseUI3.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", backupMoveChooseUI3, array);
                    backupMoveChooseUI3.V6(true);
                    if (backupMoveChooseUI3.C != 0 && backupMoveChooseUI3.B != 0) {
                        backupMoveChooseUI3.F.setEnabled(true);
                    }
                    ie0.a.h(backupMoveChooseUI3, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            backupMoveChooseUI.E.setOnClickListener(new View.OnClickListener() { // from class: cg1.f$$f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws Resources.NotFoundException {
                    int i17 = BackupMoveChooseUI.L;
                    BackupMoveChooseUI backupMoveChooseUI3 = backupMoveChooseUI;
                    backupMoveChooseUI3.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", backupMoveChooseUI3, array);
                    backupMoveChooseUI3.V6(false);
                    if (backupMoveChooseUI3.C != 0 && backupMoveChooseUI3.B != 0) {
                        backupMoveChooseUI3.F.setEnabled(true);
                    }
                    ie0.a.h(backupMoveChooseUI3, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            v1Var.k(viewInflate);
            v1Var.q();
        }
        long jR6 = backupMoveChooseUI.R6(backupMoveChooseUI.f86990f.f23566e);
        if (backupMoveChooseUI.G && jR6 > 0) {
            backupMoveChooseUI.f87000s.setVisibility(0);
            backupMoveChooseUI.Y6(jR6);
        } else if (jR6 == 0) {
            backupMoveChooseUI.f87000s.setVisibility(8);
        }
        super.d(i16);
        return true;
    }
}
