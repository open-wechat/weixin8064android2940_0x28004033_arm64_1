package cg1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveRecoverUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import si.f;

/* loaded from: classes14.dex */
public class y0 implements zf1.e {

    /* renamed from: d */
    public final /* synthetic */ BackupMoveRecoverUI f23641d;

    public y0(BackupMoveRecoverUI backupMoveRecoverUI) {
        this.f23641d = backupMoveRecoverUI;
    }

    @Override // zf1.e
    public void D(int i16) {
        zf1.g gVarE = bg1.d.i().e();
        m2.j("MicroMsg.BackupMoveRecoverUI", "onUpdateUIProgress state[%d], isActivityOnTop[%b], transferSession[%d], totalSession[%d], mergePercent[%d]", Integer.valueOf(i16), Boolean.valueOf(BackupMoveRecoverUI.f87015s), Integer.valueOf(gVarE.f444540b), Integer.valueOf(gVarE.f444541c), Integer.valueOf(gVarE.f444542d));
        BackupMoveRecoverUI backupMoveRecoverUI = this.f23641d;
        if (i16 == -100) {
            backupMoveRecoverUI.N6(1);
            return;
        }
        if (i16 == -24) {
            backupMoveRecoverUI.N6(1);
            return;
        }
        if (i16 == 1) {
            backupMoveRecoverUI.f87021n.setImageResource(R.drawable.bwk);
            backupMoveRecoverUI.f87018h.setText(R.string.a7v);
            if (!f.f(bg1.d.i().j().H)) {
                backupMoveRecoverUI.f87019i.setText(backupMoveRecoverUI.getString(R.string.a8x) + "\n" + backupMoveRecoverUI.getString(R.string.a8r));
            } else {
                backupMoveRecoverUI.f87019i.setText(R.string.a8r);
            }
            backupMoveRecoverUI.f87019i.setVisibility(0);
            backupMoveRecoverUI.f87016f.setVisibility(4);
            backupMoveRecoverUI.f87017g.setVisibility(4);
            backupMoveRecoverUI.f87022o.setVisibility(8);
            BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
            return;
        }
        if (i16 == 52) {
            backupMoveRecoverUI.f87021n.setImageResource(R.drawable.bwk);
            backupMoveRecoverUI.f87018h.setText(R.string.a8o);
            backupMoveRecoverUI.f87016f.setText(R.string.a8q);
            backupMoveRecoverUI.f87017g.setText(R.string.a8p);
            backupMoveRecoverUI.f87019i.setVisibility(4);
            backupMoveRecoverUI.f87016f.setVisibility(0);
            backupMoveRecoverUI.f87017g.setVisibility(0);
            backupMoveRecoverUI.f87022o.setVisibility(8);
            backupMoveRecoverUI.f87016f.setOnClickListener(new l0(this));
            backupMoveRecoverUI.f87017g.setOnClickListener(new p0(this));
            BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
            return;
        }
        if (i16 == -22) {
            backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_error);
            backupMoveRecoverUI.f87018h.setText(R.string.a89);
            bg1.d.i().h().e();
            backupMoveRecoverUI.f87019i.setVisibility(4);
            backupMoveRecoverUI.f87016f.setVisibility(4);
            backupMoveRecoverUI.f87017g.setVisibility(4);
            backupMoveRecoverUI.f87022o.setVisibility(8);
            BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
            return;
        }
        if (i16 == -21) {
            backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_error);
            backupMoveRecoverUI.f87018h.setText(R.string.a8k);
            backupMoveRecoverUI.f87019i.setVisibility(4);
            backupMoveRecoverUI.f87016f.setVisibility(4);
            backupMoveRecoverUI.f87017g.setVisibility(4);
            backupMoveRecoverUI.f87022o.setVisibility(8);
            BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
            return;
        }
        if (i16 == -5) {
            backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_error);
            backupMoveRecoverUI.f87018h.setText(R.string.a84);
            backupMoveRecoverUI.f87016f.setText(R.string.a9d);
            backupMoveRecoverUI.f87017g.setText(R.string.a9g);
            backupMoveRecoverUI.f87019i.setVisibility(4);
            backupMoveRecoverUI.f87016f.setVisibility(0);
            backupMoveRecoverUI.f87017g.setVisibility(0);
            backupMoveRecoverUI.f87022o.setVisibility(8);
            backupMoveRecoverUI.f87016f.setOnClickListener(new k0(this));
            backupMoveRecoverUI.f87017g.setOnClickListener(new n0(this, i16));
            BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
            return;
        }
        if (i16 == -4) {
            backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_error);
            backupMoveRecoverUI.f87018h.setText(backupMoveRecoverUI.getString(R.string.a8t, Integer.valueOf(gVarE.f444540b), Integer.valueOf(gVarE.f444541c), "0M"));
            backupMoveRecoverUI.f87019i.setText(R.string.a8b);
            backupMoveRecoverUI.f87016f.setText(R.string.a9d);
            backupMoveRecoverUI.f87017g.setText(R.string.a9g);
            backupMoveRecoverUI.f87016f.setOnClickListener(new e0(this));
            backupMoveRecoverUI.f87017g.setOnClickListener(new g0(this, i16));
            backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.ek));
            backupMoveRecoverUI.f87019i.setVisibility(0);
            backupMoveRecoverUI.f87016f.setVisibility(0);
            backupMoveRecoverUI.f87017g.setVisibility(0);
            backupMoveRecoverUI.f87022o.setVisibility(8);
            BackupMoveRecoverUI.R6(backupMoveRecoverUI);
            return;
        }
        if (i16 == -3) {
            backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_error);
            backupMoveRecoverUI.f87018h.setText(R.string.a82);
            backupMoveRecoverUI.f87019i.setText(R.string.a83);
            backupMoveRecoverUI.f87016f.setText(R.string.a9b);
            backupMoveRecoverUI.f87017g.setText(R.string.a9g);
            backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.ek));
            backupMoveRecoverUI.f87019i.setVisibility(0);
            backupMoveRecoverUI.f87016f.setVisibility(0);
            backupMoveRecoverUI.f87017g.setVisibility(0);
            backupMoveRecoverUI.f87022o.setVisibility(8);
            backupMoveRecoverUI.f87016f.setOnClickListener(new h0(this));
            backupMoveRecoverUI.f87017g.setOnClickListener(new j0(this, i16));
            BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
            return;
        }
        if (i16 == -2 || i16 == -1) {
            backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_error);
            backupMoveRecoverUI.f87018h.setText(R.string.a8e);
            String strA = zf1.l.A(backupMoveRecoverUI);
            String str = bg1.d.i().j().K;
            if (x8.K0(strA)) {
                strA = "\u79fb\u52a8\u7f51\u7edc";
            }
            if (x8.K0(str)) {
                str = "\u79fb\u52a8\u7f51\u7edc";
            }
            if (!strA.equals("wifi") && !str.equals("wifi")) {
                backupMoveRecoverUI.f87019i.setText(backupMoveRecoverUI.getString(R.string.a8f, strA, str));
            }
            backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.ek));
            backupMoveRecoverUI.f87019i.setVisibility(0);
            backupMoveRecoverUI.f87016f.setVisibility(4);
            backupMoveRecoverUI.f87017g.setVisibility(4);
            backupMoveRecoverUI.f87022o.setVisibility(8);
            BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
            return;
        }
        if (i16 == 3) {
            backupMoveRecoverUI.finish();
            return;
        }
        if (i16 == 4) {
            backupMoveRecoverUI.f87021n.setImageResource(R.drawable.bwk);
            TextView textView = backupMoveRecoverUI.f87018h;
            Integer numValueOf = Integer.valueOf(gVarE.f444540b);
            Integer numValueOf2 = Integer.valueOf(gVarE.f444541c);
            bg1.d.i().j().getClass();
            textView.setText(backupMoveRecoverUI.getString(R.string.a9h, numValueOf, numValueOf2, hg1.i.T()));
            backupMoveRecoverUI.f87019i.setText(R.string.a9v);
            backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.el));
            backupMoveRecoverUI.f87019i.setVisibility(0);
            backupMoveRecoverUI.f87016f.setVisibility(8);
            backupMoveRecoverUI.f87017g.setVisibility(0);
            backupMoveRecoverUI.f87022o.setVisibility(0);
            backupMoveRecoverUI.f87022o.setProgress(gVarE.a());
            backupMoveRecoverUI.f87022o.setOnClickListener(new c0(this));
            backupMoveRecoverUI.f87017g.setText(R.string.a9w);
            backupMoveRecoverUI.f87017g.setOnClickListener(new d0(this));
            BackupMoveRecoverUI.R6(backupMoveRecoverUI);
            return;
        }
        switch (i16) {
            case -14:
                backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_error);
                backupMoveRecoverUI.f87018h.setText(R.string.a85);
                backupMoveRecoverUI.f87019i.setVisibility(4);
                backupMoveRecoverUI.f87016f.setVisibility(4);
                backupMoveRecoverUI.f87017g.setVisibility(4);
                backupMoveRecoverUI.f87022o.setVisibility(8);
                BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
                break;
            case -13:
                backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_error);
                backupMoveRecoverUI.f87018h.setText(R.string.a8c);
                backupMoveRecoverUI.f87019i.setText(backupMoveRecoverUI.getString(R.string.a8d, x8.e0(bg1.d.i().j().T)));
                backupMoveRecoverUI.f87019i.setVisibility(0);
                backupMoveRecoverUI.f87016f.setVisibility(4);
                backupMoveRecoverUI.f87017g.setVisibility(4);
                backupMoveRecoverUI.f87022o.setVisibility(8);
                BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
                break;
            case -12:
                backupMoveRecoverUI.f87021n.setImageResource(R.drawable.bwk);
                backupMoveRecoverUI.f87018h.setText(R.string.a7v);
                backupMoveRecoverUI.f87019i.setText(R.string.a8r);
                backupMoveRecoverUI.f87019i.setVisibility(0);
                backupMoveRecoverUI.f87016f.setVisibility(4);
                backupMoveRecoverUI.f87017g.setVisibility(4);
                backupMoveRecoverUI.f87022o.setVisibility(8);
                BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
                tw4.e1.l(this.f23641d, R.string.a8a, 0, R.string.acg, 0, false, new o0(this), null, R.color.ej);
                break;
            default:
                switch (i16) {
                    case 22:
                        backupMoveRecoverUI.f87021n.setImageResource(R.drawable.bwk);
                        backupMoveRecoverUI.f87018h.setText(R.string.a9c);
                        backupMoveRecoverUI.f87019i.setText(R.string.a8r);
                        backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.el));
                        backupMoveRecoverUI.f87019i.setVisibility(0);
                        backupMoveRecoverUI.f87016f.setVisibility(4);
                        backupMoveRecoverUI.f87017g.setVisibility(4);
                        backupMoveRecoverUI.f87022o.setVisibility(8);
                        BackupMoveRecoverUI.R6(backupMoveRecoverUI);
                        break;
                    case 23:
                        backupMoveRecoverUI.f87021n.setImageResource(R.drawable.bwk);
                        TextView textView2 = backupMoveRecoverUI.f87018h;
                        Integer numValueOf3 = Integer.valueOf(gVarE.f444540b);
                        Integer numValueOf4 = Integer.valueOf(gVarE.f444541c);
                        bg1.d.i().j().getClass();
                        textView2.setText(backupMoveRecoverUI.getString(R.string.a9h, numValueOf3, numValueOf4, hg1.i.T()));
                        backupMoveRecoverUI.f87019i.setText(R.string.a8r);
                        backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.el));
                        backupMoveRecoverUI.f87019i.setVisibility(0);
                        backupMoveRecoverUI.f87016f.setVisibility(8);
                        backupMoveRecoverUI.f87017g.setVisibility(4);
                        backupMoveRecoverUI.f87022o.setVisibility(0);
                        backupMoveRecoverUI.f87022o.setProgress(gVarE.a());
                        backupMoveRecoverUI.f87022o.setOnClickListener(new q0(this));
                        BackupMoveRecoverUI.R6(backupMoveRecoverUI);
                        break;
                    case 24:
                        m2.j("MicroMsg.BackupMoveRecoverUI", "backupmove BACKUP_STATE_RECOVER_TRANSFER_FINISH isFromBanner[%b]", Boolean.valueOf(BackupMoveRecoverUI.f87014r));
                        if (!BackupMoveRecoverUI.f87014r) {
                            if (BackupMoveRecoverUI.f87015s) {
                                if (!bg1.d.i().j().h()) {
                                    m2.e("MicroMsg.BackupMoveRecoverUI", "miss recover merge data.", null);
                                    bg1.d.i().e().f444539a = -22;
                                    boolean z16 = x8.f182599a;
                                    D(-22);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 6L, 1L, false);
                                    break;
                                } else {
                                    bg1.d.i().j().j(false);
                                    break;
                                }
                            }
                        } else {
                            backupMoveRecoverUI.f87021n.setImageResource(R.drawable.bwk);
                            backupMoveRecoverUI.f87018h.setText(R.string.a9i);
                            backupMoveRecoverUI.f87019i.setText(R.string.a9k);
                            backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.el));
                            backupMoveRecoverUI.f87016f.setText(R.string.a9e);
                            backupMoveRecoverUI.f87017g.setText(R.string.a9f);
                            backupMoveRecoverUI.f87020m.setText(R.string.abw);
                            backupMoveRecoverUI.f87019i.setVisibility(0);
                            backupMoveRecoverUI.f87016f.setVisibility(0);
                            backupMoveRecoverUI.f87017g.setVisibility(0);
                            backupMoveRecoverUI.f87022o.setVisibility(8);
                            backupMoveRecoverUI.f87016f.setOnClickListener(new x0(this));
                            backupMoveRecoverUI.f87017g.setOnClickListener(new z(this, i16));
                            backupMoveRecoverUI.f87020m.setOnClickListener(new a0(this));
                            break;
                        }
                        break;
                    case 25:
                        if (BackupMoveRecoverUI.f87015s) {
                            bg1.d.i().e().f444539a = 24;
                            boolean z17 = x8.f182599a;
                            D(24);
                            break;
                        }
                        break;
                    case 26:
                        backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_recover);
                        backupMoveRecoverUI.f87018h.setText(backupMoveRecoverUI.getString(R.string.a9_, Integer.valueOf(gVarE.f444542d)));
                        backupMoveRecoverUI.f87019i.setText(R.string.a9a);
                        backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.el));
                        backupMoveRecoverUI.f87019i.setVisibility(0);
                        backupMoveRecoverUI.f87016f.setVisibility(4);
                        backupMoveRecoverUI.f87017g.setVisibility(4);
                        backupMoveRecoverUI.f87022o.setVisibility(8);
                        BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
                        break;
                    case 27:
                        backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_recover_finish);
                        backupMoveRecoverUI.f87018h.setText(R.string.a98);
                        backupMoveRecoverUI.f87019i.setText(backupMoveRecoverUI.getString(R.string.a99, Integer.valueOf(gVarE.f444540b), Integer.valueOf(gVarE.f444541c)));
                        backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.el));
                        backupMoveRecoverUI.f87016f.setText(R.string.a7i);
                        backupMoveRecoverUI.f87019i.setVisibility(0);
                        backupMoveRecoverUI.f87016f.setVisibility(0);
                        backupMoveRecoverUI.f87017g.setVisibility(4);
                        backupMoveRecoverUI.f87022o.setVisibility(8);
                        backupMoveRecoverUI.f87016f.setOnClickListener(new b0(this));
                        BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
                        break;
                    case 28:
                        backupMoveRecoverUI.f87021n.setImageResource(R.drawable.bwk);
                        backupMoveRecoverUI.f87018h.setText(R.string.a8z);
                        backupMoveRecoverUI.f87019i.setText(R.string.a91);
                        backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.el));
                        backupMoveRecoverUI.f87019i.setVisibility(0);
                        backupMoveRecoverUI.f87016f.setVisibility(0);
                        backupMoveRecoverUI.f87022o.setVisibility(8);
                        backupMoveRecoverUI.f87016f.setText(R.string.a90);
                        backupMoveRecoverUI.f87016f.setOnClickListener(new r0(this));
                        backupMoveRecoverUI.f87017g.setVisibility(0);
                        backupMoveRecoverUI.f87017g.setText(R.string.a9g);
                        backupMoveRecoverUI.f87017g.setOnClickListener(new s0(this));
                        BackupMoveRecoverUI.R6(backupMoveRecoverUI);
                        break;
                    case 29:
                        backupMoveRecoverUI.f87021n.setImageResource(R.drawable.bwk);
                        backupMoveRecoverUI.f87018h.setText(R.string.a9o);
                        backupMoveRecoverUI.f87019i.setText(R.string.a9q);
                        backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.el));
                        backupMoveRecoverUI.f87019i.setVisibility(0);
                        backupMoveRecoverUI.f87016f.setVisibility(0);
                        backupMoveRecoverUI.f87022o.setVisibility(8);
                        backupMoveRecoverUI.f87016f.setText(R.string.a9n);
                        backupMoveRecoverUI.f87016f.setOnClickListener(new t0(this));
                        backupMoveRecoverUI.f87017g.setVisibility(0);
                        backupMoveRecoverUI.f87017g.setText(R.string.a7w);
                        backupMoveRecoverUI.f87017g.setOnClickListener(new v0(this, i16));
                        backupMoveRecoverUI.f87020m.setText(R.string.abw);
                        backupMoveRecoverUI.f87020m.setOnClickListener(new w0(this));
                        break;
                    case 30:
                        backupMoveRecoverUI.f87021n.setImageResource(R.raw.backup_move_recover);
                        backupMoveRecoverUI.f87018h.setText(R.string.abv);
                        backupMoveRecoverUI.f87019i.setText(R.string.a9a);
                        backupMoveRecoverUI.f87019i.setTextColor(backupMoveRecoverUI.getResources().getColor(R.color.el));
                        backupMoveRecoverUI.f87019i.setVisibility(0);
                        backupMoveRecoverUI.f87016f.setVisibility(4);
                        backupMoveRecoverUI.f87017g.setVisibility(4);
                        backupMoveRecoverUI.f87022o.setVisibility(8);
                        BackupMoveRecoverUI.Q6(backupMoveRecoverUI);
                        break;
                }
        }
    }

    @Override // zf1.e
    public void H() {
    }
}
