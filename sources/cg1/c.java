package cg1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import nt0.x1;
import x90.x;

/* loaded from: classes13.dex */
public class c extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final BackupMoveChooseUI f23565d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f23566e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public rg1.e f23567f;

    /* renamed from: g, reason: collision with root package name */
    public int f23568g;

    public c(BackupMoveChooseUI backupMoveChooseUI) {
        this.f23565d = backupMoveChooseUI;
    }

    public LinkedList a(PLong pLong, PInt pInt) {
        LinkedList linkedList = new LinkedList();
        HashSet hashSet = this.f23566e;
        if (hashSet.size() <= 0) {
            return linkedList;
        }
        if (pLong == null) {
            pLong = new PLong();
        }
        pLong.value = 0L;
        if (pInt == null) {
            pInt = new PInt();
        }
        pInt.value = 0;
        c();
        for (int i16 = 0; i16 < getCount(); i16++) {
            if (hashSet.contains(Integer.valueOf(i16))) {
                zf1.i iVar = (zf1.i) c().get(i16);
                linkedList.add(iVar);
                pLong.value += iVar.f444558g;
                pInt.value = (int) (pInt.value + iVar.f444559h);
            }
        }
        m2.j("MicroMsg.BackupMoveChooseAdapter", "finishSelected usernameSize:%d, convSize:%d, convMsgCount:%d", Integer.valueOf(linkedList.size()), Long.valueOf(pLong.value), Integer.valueOf(pInt.value));
        return linkedList;
    }

    public LinkedList c() {
        return this.f23567f.b();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        c();
        return c().size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (zf1.i) c().get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return -1L;
    }

    @Override // android.widget.Adapter
    public View getView(final int i16, View view, ViewGroup viewGroup) {
        e eVar;
        String strC;
        BackupMoveChooseUI backupMoveChooseUI = this.f23565d;
        if (view == null) {
            view = backupMoveChooseUI.getLayoutInflater().inflate(R.layout.f44270je, viewGroup, false);
            eVar = new e(this);
            eVar.f23576a = (ImageView) view.findViewById(R.id.a_4);
            eVar.f23577b = (TextView) view.findViewById(R.id.odf);
            eVar.f23578c = (TextView) view.findViewById(R.id.cut);
            eVar.f23579d = (CheckBox) view.findViewById(R.id.mie);
            eVar.f23580e = (RelativeLayout) view.findViewById(R.id.mif);
            eVar.f23581f = (ProgressBar) view.findViewById(R.id.imb);
            view.setTag(eVar);
        } else {
            eVar = (e) view.getTag();
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: cg1.c$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                c cVar = this.f23569d;
                cVar.getClass();
                ArrayList arrayList = new ArrayList();
                int i17 = i16;
                arrayList.add(Integer.valueOf(i17));
                arrayList.add(view2);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cVar, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(i17));
                arrayList2.add(view2);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cVar, array2);
                HashSet hashSet = cVar.f23566e;
                if (hashSet.contains(Integer.valueOf(i17))) {
                    hashSet.remove(Integer.valueOf(i17));
                } else {
                    hashSet.add(Integer.valueOf(i17));
                }
                cVar.notifyDataSetChanged();
                cVar.f23565d.U6(hashSet);
                ie0.a.h(cVar, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(cVar, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        if (i16 >= getCount()) {
            m2.e("MicroMsg.BackupMoveChooseAdapter", "getView error, position:%d, count:%d", Integer.valueOf(i16), Integer.valueOf(getCount()));
            return view;
        }
        zf1.i iVar = (zf1.i) c().get(i16);
        eVar.f23580e.setOnClickListener(new d(this, i16));
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(eVar.f23576a, iVar.f444555d);
        if (backupMoveChooseUI.G) {
            long j16 = iVar.f444558g;
            if (j16 >= 0) {
                if (this.f23568g == 1) {
                    eVar.f23578c.setText(zf1.l.w(iVar.f444557f[1]));
                } else {
                    eVar.f23578c.setText(zf1.l.w(j16));
                }
                eVar.f23578c.setVisibility(0);
                eVar.f23581f.setVisibility(8);
            } else {
                eVar.f23578c.setVisibility(8);
                eVar.f23581f.setVisibility(0);
            }
        } else {
            eVar.f23578c.setVisibility(8);
            eVar.f23581f.setVisibility(8);
        }
        if (d3.E4(iVar.f444555d)) {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str = iVar.f444555d;
            ((o53.a) u0Var).getClass();
            strC = x1.d(str, str);
        } else {
            p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
            String str2 = iVar.f444555d;
            ((o53.a) u0Var2).getClass();
            strC = x1.c(str2);
        }
        TextView textView = eVar.f23577b;
        x xVar = (x) bv4.n0.c(x.class);
        if (strC == null) {
            strC = "\u7fa4\u804a";
        }
        float textSize = eVar.f23577b.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(backupMoveChooseUI, strC, textSize));
        if (this.f23566e.contains(Integer.valueOf(i16))) {
            eVar.f23579d.setChecked(true);
        } else {
            eVar.f23579d.setChecked(false);
        }
        return view;
    }
}
