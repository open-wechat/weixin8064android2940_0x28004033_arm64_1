package com.tencent.mm.plugin.backup.backupmoveui;

import ag1.m;
import ag1.n;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import cg1.c;
import cg1.g;
import cg1.h;
import cg1.k;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.widget.dialog.MMFilterDialog;
import com.tencent.mm.ui.widget.dialog.MMFilterDialog$$d;
import com.tencent.mm.ui.widget.dialog.m2;
import com.tencent.mm.ui.widget.picker.o;
import com.tencent.rtmp.TXLiveConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import ot4.d;
import rg1.e;
import rg1.f;
import rg1.j;
import tw4.a;
import zf1.i;
import zf1.l;

@a(3)
/* loaded from: classes13.dex */
public class BackupMoveChooseUI extends MMWizardActivity {
    public static final /* synthetic */ int L = 0;
    public String A;
    public long B;
    public long C;
    public TextView D;
    public TextView E;
    public View F;
    public m2 I;

    /* renamed from: g */
    public ListView f86991g;

    /* renamed from: h */
    public TextView f86992h;

    /* renamed from: i */
    public TextView f86993i;

    /* renamed from: m */
    public ProgressBar f86994m;

    /* renamed from: n */
    public View f86995n;

    /* renamed from: o */
    public MMFilterDialog f86996o;

    /* renamed from: p */
    public LinearLayout f86997p;

    /* renamed from: q */
    public LinearLayout f86998q;

    /* renamed from: r */
    public TextView f86999r;

    /* renamed from: s */
    public TextView f87000s;

    /* renamed from: t */
    public TextView f87001t;

    /* renamed from: u */
    public Button f87002u;

    /* renamed from: x */
    public long f87005x;

    /* renamed from: y */
    public long f87006y;

    /* renamed from: f */
    public final c f86990f = new c(this);

    /* renamed from: v */
    public int f87003v = 0;

    /* renamed from: w */
    public int f87004w = 0;

    /* renamed from: z */
    public final SimpleDateFormat f87007z = new SimpleDateFormat("yyyy.MM.dd");
    public boolean G = false;
    public boolean H = false;

    /* renamed from: J */
    public final m f86989J = new k(this);
    public final n K = new cg1.m(this);

    public void Q6() {
        PLong pLong = new PLong();
        PInt pInt = new PInt();
        c cVar = this.f86990f;
        LinkedList linkedListA = cVar.a(pLong, pInt);
        LinkedList linkedListU = l.u(linkedListA);
        S6().c(linkedListA);
        T6().b(linkedListU);
        j jVar = (j) S6();
        jVar.getClass();
        d.b(new f(jVar), "BackupMoveChooseServer.calculateChooseConvSize");
        if (!(cVar.f23566e.size() == cVar.getCount()) && !S6().f345616g) {
            j jVar2 = (j) S6();
            jVar2.getClass();
            d.b(new f(jVar2), "BackupMoveChooseServer.calculateChooseConvSize");
        }
        W6(linkedListA);
        MMWizardActivity.O6(this, new Intent(this, (Class<?>) BackupMoveQRCodeUI.class));
        g0.INSTANCE.idkeyStat(485L, 23L, 1L, false);
    }

    public long R6(HashSet hashSet) {
        LinkedList linkedListB = S6().b();
        long j16 = 0;
        if (linkedListB.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BackupMoveChooseUI", "onClickCheckBox convInfo is null.", null);
            return 0L;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue < linkedListB.size()) {
                j16 += this.f87004w == 1 ? ((i) linkedListB.get(iIntValue)).f444557f[1] : ((i) linkedListB.get(iIntValue)).f444558g;
            }
        }
        return j16;
    }

    public e S6() {
        return bg1.d.i().l();
    }

    public zf1.m T6() {
        return bg1.d.i().k();
    }

    public void U6(HashSet hashSet) {
        LinkedList linkedListB = S6().b();
        if (linkedListB.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BackupMoveChooseUI", "onClickCheckBox convInfo is null.", null);
            return;
        }
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        long j16 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue < linkedListB.size()) {
                j16 = this.f87004w == 1 ? j16 + ((i) linkedListB.get(iIntValue)).f444557f[1] : j16 + ((i) linkedListB.get(iIntValue)).f444558g;
            } else {
                hashSet2.add(Integer.valueOf(iIntValue));
            }
        }
        Iterator it5 = hashSet2.iterator();
        while (it5.hasNext()) {
            hashSet.remove((Integer) it5.next());
        }
        if (hashSet.size() != 0 || j16 > 0) {
            this.f87002u.setEnabled(true);
            if (hashSet.size() == this.f86990f.getCount()) {
                this.f86992h.setText(R.string.a76);
            } else {
                this.f86992h.setText(R.string.a75);
            }
            View view = this.f86995n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "onClickCheckBox", "(Ljava/util/HashSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "onClickCheckBox", "(Ljava/util/HashSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f86997p.setVisibility(0);
            if (!this.G || j16 <= 0) {
                this.f87000s.setVisibility(8);
                this.f86998q.setVisibility(0);
                this.f86999r.setText(getString(R.string.a7d, Integer.valueOf(hashSet.size())));
            } else {
                this.f87000s.setVisibility(0);
                Y6(j16);
            }
        } else {
            this.f87000s.setVisibility(8);
            this.f87002u.setEnabled(false);
            this.f86992h.setText(R.string.a75);
            this.f86999r.setText("");
        }
        a7();
    }

    public final void V6(final boolean z16) throws Resources.NotFoundException {
        o oVar = new o(this);
        oVar.f198901o = new com.tencent.mm.ui.widget.picker.n() { // from class: cg1.f$$g
            @Override // com.tencent.mm.ui.widget.picker.n
            public final void onResult(boolean z17, int i16, int i17, int i18) {
                View view;
                int i19 = BackupMoveChooseUI.L;
                BackupMoveChooseUI backupMoveChooseUI = this.f23591a;
                backupMoveChooseUI.getClass();
                if (z17) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(i16, i17 - 1, i18);
                    if (z16) {
                        calendar.set(11, 0);
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        long timeInMillis = calendar.getTimeInMillis();
                        backupMoveChooseUI.B = timeInMillis;
                        backupMoveChooseUI.Z6(backupMoveChooseUI.D, timeInMillis);
                    } else {
                        calendar.set(11, 23);
                        calendar.set(12, 59);
                        calendar.set(13, 59);
                        calendar.set(14, 999);
                        long timeInMillis2 = calendar.getTimeInMillis();
                        backupMoveChooseUI.C = timeInMillis2;
                        backupMoveChooseUI.Z6(backupMoveChooseUI.E, timeInMillis2);
                    }
                    if (backupMoveChooseUI.C == 0 || backupMoveChooseUI.B == 0 || (view = backupMoveChooseUI.F) == null) {
                        return;
                    }
                    view.setEnabled(true);
                }
            }
        };
        Calendar calendar = Calendar.getInstance();
        int i16 = calendar.get(1);
        int i17 = calendar.get(2) + 1;
        int i18 = calendar.get(5);
        oVar.d(i16, i17, i18);
        oVar.e(i16, i17, i18);
        oVar.f(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, 1, 21);
        oVar.h();
    }

    public void W6(LinkedList linkedList) {
        int i16 = this.f87003v;
        int i17 = 0;
        if (i16 == 1 && this.f87004w == 1) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(485L, 26L, 1L, false);
            g0Var.idkeyStat(485L, 27L, 1L, false);
            g0Var.c(11788, 7);
            g0Var.c(11788, 14, Long.valueOf(System.currentTimeMillis()), Long.valueOf(this.f87005x), Long.valueOf(this.f87006y));
        } else if (i16 == 1) {
            g0 g0Var2 = g0.INSTANCE;
            g0Var2.idkeyStat(485L, 26L, 1L, false);
            g0Var2.c(11788, 5);
            g0Var2.c(11788, 14, Long.valueOf(System.currentTimeMillis()), Long.valueOf(this.f87005x), Long.valueOf(this.f87006y));
        } else if (this.f87004w == 1) {
            g0 g0Var3 = g0.INSTANCE;
            g0Var3.idkeyStat(485L, 27L, 1L, false);
            g0Var3.c(11788, 6);
        } else {
            c cVar = this.f86990f;
            if (cVar.f23566e.size() == cVar.getCount()) {
                g0 g0Var4 = g0.INSTANCE;
                g0Var4.idkeyStat(485L, 22L, 1L, false);
                g0Var4.c(11788, 4);
                i17 = 1;
            }
        }
        g0 g0Var5 = g0.INSTANCE;
        g0Var5.c(11788, 13, Integer.valueOf(linkedList.size()), Integer.valueOf(i17));
        g0Var5.c(11788, 8);
    }

    public void X6(int i16, long j16, long j17, int i17) {
        T6().a(i16, j16, j17, i17);
        this.f87004w = i17;
        if (this.f87003v == i16 && this.f87005x == j16 && this.f87006y == j17) {
            return;
        }
        this.f87003v = i16;
        this.f87005x = j16;
        this.f87006y = j17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupMoveChooseUI", "selectTimeAndType timeMode:%d, startTime:%d, endTime:%d, contentType:%d", Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i17));
        if (this.f87003v == 1) {
            View view = this.f86995n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "setSelectExtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "setSelectExtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f86997p.setVisibility(0);
        }
        if (this.f87004w == 1) {
            View view2 = this.f86995n;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "setSelectExtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "setSelectExtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f86997p.setVisibility(0);
        }
        a7();
        this.f86994m.setVisibility(0);
        this.f86993i.setVisibility(4);
        this.f86991g.setVisibility(4);
        S6().a(i17, i16, j16, j17);
    }

    public void Y6(long j16) {
        this.f87000s.setText(getResources().getString(R.string.a77, l.w(j16)));
    }

    public final void Z6(TextView textView, long j16) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j16);
        calendar.get(5);
        if (textView != null) {
            textView.setText(getString(R.string.a7h, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))));
            textView.setTextColor(getResources().getColor(R.color.f5));
        }
    }

    public final void a7() {
        if (this.f86998q.getVisibility() == 8) {
            View view = this.f86995n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "updateChooseExtInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "updateChooseExtInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f86997p.setVisibility(8);
            return;
        }
        View view2 = this.f86995n;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "updateChooseExtInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "updateChooseExtInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f86997p.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.j4;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        if (this.H) {
            setMMTitle(R.string.ac9);
        } else {
            setMMTitle(R.string.aca);
        }
        this.f86996o = (MMFilterDialog) findViewById(R.id.e4f);
        this.f86991g = (ListView) findViewById(R.id.aav);
        e eVarS6 = S6();
        c cVar = this.f86990f;
        cVar.f23567f = eVarS6;
        this.f86991g.setAdapter((ListAdapter) cVar);
        this.f86991g.setEmptyView(findViewById(R.id.aax));
        this.f86992h = (TextView) findViewById(R.id.ab3);
        this.f86993i = (TextView) findViewById(R.id.aaw);
        this.f86994m = (ProgressBar) findViewById(R.id.ab2);
        this.f86995n = findViewById(R.id.ab1);
        this.f86997p = (LinearLayout) findViewById(R.id.aaz);
        this.f86998q = (LinearLayout) findViewById(R.id.ab4);
        this.f86999r = (TextView) findViewById(R.id.ab6);
        this.f87000s = (TextView) findViewById(R.id.abj);
        ((TextView) findViewById(R.id.ab5)).setText(R.string.a7t);
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: cg1.f$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = BackupMoveChooseUI.L;
                this.f23584d.finish();
                return false;
            }
        });
        Button button = (Button) findViewById(R.id.ab0);
        this.f87002u = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: cg1.f$$b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = BackupMoveChooseUI.L;
                BackupMoveChooseUI backupMoveChooseUI = this.f23585d;
                backupMoveChooseUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", backupMoveChooseUI, array);
                backupMoveChooseUI.Q6();
                ie0.a.h(backupMoveChooseUI, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f87002u.setEnabled(false);
        this.f86992h.setOnClickListener(new cg1.i(this));
        if (S6().f345615f) {
            if (S6().b().size() == 0) {
                int i16 = this.f87003v;
                if (i16 == 0) {
                    this.f86993i.setText(R.string.a7s);
                } else if (i16 == 1) {
                    this.f86993i.setText(R.string.abz);
                }
                this.f86993i.setVisibility(0);
            }
            this.f86994m.setVisibility(4);
        } else if (S6().f345615f) {
            this.f86994m.setVisibility(4);
        } else {
            this.f86992h.setTextColor(getResources().getColor(R.color.el));
            this.f86992h.setClickable(false);
            this.f86994m.setVisibility(0);
        }
        Resources resources = getResources();
        g gVar = new g(this, resources.getStringArray(R.array.b), 0);
        this.I = gVar;
        MMFilterDialog mMFilterDialog = this.f86996o;
        mMFilterDialog.getClass();
        gVar.f198515a = new MMFilterDialog$$d(mMFilterDialog);
        ((ArrayList) mMFilterDialog.f198307q).add(gVar);
        mMFilterDialog.f198303m.notifyItemInserted(r5.size() - 1);
        String[] stringArray = resources.getStringArray(R.array.c);
        String[] strArrSplit = (this.H ? stringArray[2] : stringArray[1]).split("\n");
        String[] strArr = {stringArray[0], strArrSplit[0]};
        MMFilterDialog mMFilterDialog2 = this.f86996o;
        h hVar = new h(this, strArr, 0, strArrSplit);
        mMFilterDialog2.getClass();
        hVar.f198515a = new MMFilterDialog$$d(mMFilterDialog2);
        ((ArrayList) mMFilterDialog2.f198307q).add(hVar);
        mMFilterDialog2.f198303m.notifyItemInserted(r0.size() - 1);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BackupMoveChooseUI", "onActivityResult result error! resultCode:%d", Integer.valueOf(i17));
        } else {
            X6(intent.getIntExtra("BACKUP_SELECT_TIME_MODE", this.f87003v), intent.getLongExtra("BACKUP_SELECT_TIME_START_TIME", 0L), intent.getLongExtra("BACKUP_SELECT_TIME_END_TIME", 0L), intent.getIntExtra("BACKUP_SELECT_CONTENT_TYPE", this.f87004w));
        }
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        initView();
        this.G = getIntent().getBooleanExtra("isMigrate", false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        S6().f345613d = this.f86989J;
        S6().f345614e = this.K;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        S6().f345613d = null;
        S6().f345614e = null;
    }
}
