package jg1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.gk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import rd5.t0;

/* loaded from: classes14.dex */
public class d extends yp4.b {

    /* renamed from: m */
    public View f279789m;

    /* renamed from: n */
    public TextView f279790n;

    /* renamed from: o */
    public View f279791o;

    /* renamed from: p */
    public int f279792p;

    /* renamed from: q */
    public int f279793q;

    public d(Context context) {
        super(context);
        this.f279789m = null;
        this.f279790n = null;
        this.f279792p = 100;
        this.f279793q = 100;
        c cVar = new c(this);
        m2.j("MicroMsg.BackupChatBanner", "new BackupChatBanner.", null);
        if (!fg1.c.o().j()) {
            fg1.c.i().e().f444539a = -100;
            boolean z16 = x8.f182599a;
        }
        bg1.d.i().e().f444539a = -100;
        boolean z17 = x8.f182599a;
        r2 r2VarQ = n8.b().q();
        y2 y2Var = y2.USERINFO_BACKUP_PC_MERGERING_BOOLEAN;
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) r2VarQ.m(y2Var, bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) n8.b().q().m(y2.USERINFO_BACKUP_MOVE_MERGERING_BOOLEAN, bool)).booleanValue();
        m2.j("MicroMsg.BackupChatBanner", "initialize, isPcMerging:%s, isMoveMerging:%s", Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2));
        if (zBooleanValue && fg1.c.i().k().e()) {
            zf1.f.f444530g = 1;
            fg1.c.i().e().f444539a = 24;
        } else if (zBooleanValue2 && bg1.d.i().j().h()) {
            zf1.f.f444530g = 22;
            bg1.d.i().e().f444539a = 24;
        }
        fg1.c.i().l().f228961b = cVar;
        fg1.c.i().k().f229027o = cVar;
        bg1.d.i().j().Q = cVar;
        r4 r4VarH = r4.H("MMKV_BACKUP");
        boolean z18 = r4VarH.getBoolean("MMKV_BACKUP_NEED_REPORT", false);
        int i16 = r4VarH.getInt("MMKV_BACKUP_TRY_TIME", 0);
        if (!z18 || i16 <= 0) {
            return;
        }
        ((t0) t0.f344539d).g(new a(this, r4VarH, i16));
    }

    @Override // yp4.b
    public void a() {
    }

    @Override // yp4.b
    public int c() {
        return R.layout.jk;
    }

    @Override // yp4.b
    public int d() {
        return 3;
    }

    @Override // yp4.b
    public void i(View view) {
        this.f279790n = (TextView) view.findViewById(R.id.ac7);
        this.f279789m = view.findViewById(R.id.ac5);
        this.f279791o = view.findViewById(R.id.af3);
        View viewFindViewById = view.findViewById(R.id.ac5);
        this.f279789m = viewFindViewById;
        viewFindViewById.setOnClickListener(new b(this));
    }

    @Override // yp4.b
    public boolean j() {
        boolean zR;
        int i16 = zf1.f.f444530g;
        if (i16 == 1) {
            zf1.g gVarE = fg1.c.i().e();
            gVarE.getClass();
            boolean z16 = x8.f182599a;
            zR = r(gVarE.f444539a);
        } else if (i16 != 22) {
            zR = false;
        } else {
            zf1.g gVarE2 = bg1.d.i().e();
            gVarE2.getClass();
            boolean z17 = x8.f182599a;
            zR = q(gVarE2.f444539a);
        }
        if (zR) {
            g();
        } else if (!this.f438414i) {
            return false;
        }
        boolean z18 = this.f438409d;
        if (z18 && this.f438410e) {
            this.f279789m.setBackgroundResource(R.drawable.b73);
            this.f279790n.setBackground(null);
        } else if (z18) {
            this.f279791o.setBackgroundResource(R.drawable.aj6);
            this.f279789m.setBackgroundResource(R.drawable.c7z);
            this.f279790n.setBackgroundResource(R.drawable.bfj);
        } else if (this.f438410e) {
            this.f279791o.setBackgroundResource(R.drawable.aj6);
            this.f279789m.setBackgroundResource(R.drawable.bfj);
            this.f279790n.setBackground(null);
        } else {
            this.f279791o.setBackgroundResource(R.drawable.aj6);
            this.f279789m.setBackground(null);
            this.f279790n.setBackgroundResource(R.drawable.bfj);
        }
        if (i16 == 1) {
            zf1.g gVarE3 = fg1.c.i().e();
            gVarE3.getClass();
            boolean z19 = x8.f182599a;
            p(gVarE3.f444539a);
        } else if (i16 != 22) {
            View view = this.f279789m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            zf1.g gVarE4 = bg1.d.i().e();
            gVarE4.getClass();
            boolean z26 = x8.f182599a;
            o(gVarE4.f444539a);
        }
        return zR;
    }

    public final void m(boolean z16) {
        m2.j("MicroMsg.BackupChatBanner", "jumpToBackupMoveRecoverUI, isRecoverTransferFinishFromBanner[%b]", Boolean.valueOf(z16));
        WeakReference weakReference = this.f438412g;
        if (x8.U0((Context) weakReference.get())) {
            Intent className = new Intent().setClassName((Context) weakReference.get(), "com.tencent.mm.plugin.backup.backupmoveui.BackupMoveRecoverUI");
            className.putExtra("isRecoverTransferFinishFromBanner", z16);
            MMWizardActivity.O6((Context) weakReference.get(), className);
        }
    }

    public final void n(boolean z16) {
        m2.j("MicroMsg.BackupChatBanner", "jumpToBackupPcUI", null);
        WeakReference weakReference = this.f438412g;
        if (x8.U0((Context) weakReference.get())) {
            if (fg1.c.i().j().i()) {
                Intent intent = new Intent((Context) weakReference.get(), (Class<?>) BackupMigratePCUI.class);
                intent.putExtra("isRecoverTransferFinishFromBanner", z16);
                MMWizardActivity.O6((Context) weakReference.get(), intent);
            } else {
                Intent className = new Intent().setClassName((Context) weakReference.get(), "com.tencent.mm.plugin.backup.backuppcui.BackupPcUI");
                className.putExtra("isRecoverTransferFinishFromBanner", z16);
                MMWizardActivity.O6((Context) weakReference.get(), className);
            }
        }
    }

    public final boolean o(int i16) {
        LinearLayout linearLayout = this.f438413h;
        zf1.g gVarE = bg1.d.i().e();
        WeakReference weakReference = this.f438412g;
        if (i16 == 4 || i16 == 5 || i16 == 23) {
            View view = this.f279789m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_migration_recieve, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
            TextView textView = (TextView) linearLayout.findViewById(R.id.ac7);
            Context context = a3.f181960a;
            Integer numValueOf = Integer.valueOf(gVarE.f444540b);
            Integer numValueOf2 = Integer.valueOf(gVarE.f444541c);
            bg1.d.i().j().getClass();
            textView.setText(context.getString(R.string.a9h, numValueOf, numValueOf2, hg1.i.T()));
            return true;
        }
        if (i16 == this.f279793q) {
            return true;
        }
        this.f279793q = i16;
        if (i16 != -4) {
            if (i16 == 22) {
                View view2 = this.f279789m;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_migration_recieve, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.a9c));
                return true;
            }
            if (i16 != 52) {
                switch (i16) {
                    case 24:
                        break;
                    case 25:
                        View view3 = this.f279789m;
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_migration_recieve, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                        ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.a9j));
                        return true;
                    case 26:
                    case 27:
                        View view4 = this.f279789m;
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        if (x8.U0((Context) weakReference.get())) {
                            m(true);
                        }
                        return true;
                    case 28:
                        break;
                    default:
                        View view5 = this.f279789m;
                        ArrayList arrayList5 = new ArrayList();
                        ThreadLocal threadLocal5 = je0.c.f279565a;
                        arrayList5.add(8);
                        Collections.reverse(arrayList5);
                        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(view5, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return false;
                }
            }
            if (x8.U0((Context) weakReference.get())) {
                m(true);
            }
            return true;
        }
        View view6 = this.f279789m;
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshMoveRecoverState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_migration_recieve, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
        ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.a81));
        return true;
    }

    public final boolean p(int i16) {
        zf1.g gVarE = fg1.c.i().e();
        boolean zI = fg1.c.i().j().i();
        m2.j("MicroMsg.BackupChatBanner", "refreshPcState:%d, isMigrating:%b", Integer.valueOf(i16), Boolean.valueOf(zI));
        LinearLayout linearLayout = this.f438413h;
        WeakReference weakReference = this.f438412g;
        if (i16 == -25) {
            View view = this.f279789m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (zI) {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_migration_move_to_computer, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
            } else {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
            }
            ((TextView) linearLayout.findViewById(R.id.ac7)).setText(linearLayout.getResources().getString(R.string.a8z));
            return true;
        }
        if (i16 == 14) {
            View view2 = this.f279789m;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (zI) {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_migration_move_to_computer, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                ((TextView) linearLayout.findViewById(R.id.ac7)).setText(linearLayout.getResources().getString(R.string.abf, hg1.i.Q(), hg1.i.T()));
            } else {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                TextView textView = (TextView) linearLayout.findViewById(R.id.ac7);
                Context context = a3.f181960a;
                Integer numValueOf = Integer.valueOf(gVarE.f444540b);
                Integer numValueOf2 = Integer.valueOf(gVarE.f444541c);
                fg1.c.i().j().getClass();
                textView.setText(context.getString(R.string.abe, numValueOf, numValueOf2, hg1.i.T()));
            }
            return true;
        }
        if (i16 == 23) {
            View view3 = this.f279789m;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (zI) {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_migration_move_to_computer, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                ((TextView) linearLayout.findViewById(R.id.ac7)).setText(linearLayout.getResources().getString(R.string.abf, hg1.i.Q(), hg1.i.T()));
            } else {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                TextView textView2 = (TextView) linearLayout.findViewById(R.id.ac7);
                Context context2 = a3.f181960a;
                Integer numValueOf3 = Integer.valueOf(gVarE.f444540b);
                Integer numValueOf4 = Integer.valueOf(gVarE.f444541c);
                fg1.c.i().j().getClass();
                textView2.setText(context2.getString(R.string.ab1, numValueOf3, numValueOf4, hg1.i.T()));
            }
            return true;
        }
        if (i16 == 4 || i16 == 5) {
            View view4 = this.f279789m;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (1 == fg1.c.i().j().f228972a || 3 == fg1.c.i().j().f228972a) {
                if (zI) {
                    ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_migration_move_to_computer, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                    ((TextView) linearLayout.findViewById(R.id.ac7)).setText(linearLayout.getResources().getString(R.string.abf, hg1.i.Q(), hg1.i.T()));
                } else {
                    ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                    TextView textView3 = (TextView) linearLayout.findViewById(R.id.ac7);
                    Context context3 = a3.f181960a;
                    Integer numValueOf5 = Integer.valueOf(gVarE.f444540b);
                    Integer numValueOf6 = Integer.valueOf(gVarE.f444541c);
                    fg1.c.i().j().getClass();
                    textView3.setText(context3.getString(R.string.abe, numValueOf5, numValueOf6, hg1.i.T()));
                }
            } else if (2 == fg1.c.i().j().f228972a || 4 == fg1.c.i().j().f228972a) {
                if (zI) {
                    ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                    ((TextView) linearLayout.findViewById(R.id.ac7)).setText(linearLayout.getResources().getString(R.string.abf, hg1.i.Q(), hg1.i.T()));
                } else {
                    ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                    TextView textView4 = (TextView) linearLayout.findViewById(R.id.ac7);
                    Context context4 = a3.f181960a;
                    Integer numValueOf7 = Integer.valueOf(gVarE.f444540b);
                    Integer numValueOf8 = Integer.valueOf(gVarE.f444541c);
                    fg1.c.i().j().getClass();
                    textView4.setText(context4.getString(R.string.ab1, numValueOf7, numValueOf8, hg1.i.T()));
                }
            }
            return true;
        }
        if (i16 == this.f279792p) {
            return true;
        }
        this.f279792p = i16;
        if (i16 != -4) {
            if (i16 != 12) {
                if (i16 == 15) {
                    View view5 = this.f279789m;
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                    ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(zI ? R.string.abg : R.string.a_w));
                    return true;
                }
                if (i16 != 22) {
                    switch (i16) {
                        case 24:
                            if (fg1.c.o().f228983l) {
                                fg1.c.o().f228983l = false;
                                n(true);
                            }
                            ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                            ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.ab3));
                            return true;
                        case 25:
                            View view6 = this.f279789m;
                            ArrayList arrayList6 = new ArrayList();
                            ThreadLocal threadLocal6 = je0.c.f279565a;
                            arrayList6.add(0);
                            Collections.reverse(arrayList6);
                            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                            ie0.a.f(view6, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                            ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.ab3));
                            return true;
                        case 26:
                        case 27:
                            View view7 = this.f279789m;
                            ArrayList arrayList7 = new ArrayList();
                            ThreadLocal threadLocal7 = je0.c.f279565a;
                            arrayList7.add(8);
                            Collections.reverse(arrayList7);
                            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                            ie0.a.f(view7, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            if (x8.U0((Context) weakReference.get())) {
                                n(true);
                            }
                            return true;
                        case 28:
                            break;
                        default:
                            View view8 = this.f279789m;
                            ArrayList arrayList8 = new ArrayList();
                            ThreadLocal threadLocal8 = je0.c.f279565a;
                            arrayList8.add(8);
                            Collections.reverse(arrayList8);
                            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                            ie0.a.f(view8, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            return false;
                    }
                }
            }
            fg1.c.o().f228983l = true;
            View view9 = this.f279789m;
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (1 == fg1.c.i().j().f228972a || 3 == fg1.c.i().j().f228972a || 2 == fg1.c.i().j().f228972a || 4 == fg1.c.i().j().f228972a) {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
            }
            ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.aaq));
            return true;
        }
        View view10 = this.f279789m;
        ArrayList arrayList10 = new ArrayList();
        ThreadLocal threadLocal10 = je0.c.f279565a;
        arrayList10.add(0);
        Collections.reverse(arrayList10);
        ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
        ie0.a.f(view10, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshPcState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (1 == fg1.c.i().j().f228972a || 3 == fg1.c.i().j().f228972a) {
            if (zI) {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_error, ((Context) weakReference.get()).getResources().getColor(R.color.ac)));
                ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.abh));
            } else {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.aa6));
            }
        } else if (2 == fg1.c.i().j().f228972a || 4 == fg1.c.i().j().f228972a) {
            if (zI) {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_error, ((Context) weakReference.get()).getResources().getColor(R.color.ac)));
                ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.abh));
            } else {
                ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_outlined_display_mobile, ((Context) weakReference.get()).getResources().getColor(R.color.BW_50)));
                ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.aa7));
            }
        }
        return true;
    }

    public final boolean q(int i16) {
        if (i16 != -100 || i16 != this.f279793q) {
            m2.j("MicroMsg.BackupChatBanner", "refreshMoveRecoverState backupMode[%d], backupMoveState[%d]", Integer.valueOf(zf1.f.f444530g), Integer.valueOf(i16));
        }
        if (i16 != 4 && i16 != 5 && i16 != 23 && i16 != this.f279793q && i16 != -4 && i16 != 22 && i16 != 52) {
            switch (i16) {
            }
            return true;
        }
        return true;
    }

    public final boolean r(int i16) {
        m2.j("MicroMsg.BackupChatBanner", "refreshPcState:%d, isMigrating:%b", Integer.valueOf(i16), Boolean.valueOf(fg1.c.i().j().i()));
        if (i16 != -25 && i16 != 14 && i16 != 23 && i16 != 4 && i16 != 5 && i16 != this.f279792p && i16 != -4 && i16 != 12 && i16 != 15 && i16 != 22) {
            switch (i16) {
            }
            return true;
        }
        return true;
    }
}
