package com.tencent.mm.plugin.mv.ui.free;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.BaseMusicMvUI;
import com.tencent.mm.plugin.mv.ui.uic.h6;
import com.tencent.mm.plugin.mv.ui.uic.k6;
import com.tencent.mm.plugin.mv.ui.uic.x6;
import com.tencent.mm.ui.widget.dialog.i1;
import da3.z0;
import eb3.k;
import eb3.l;
import eb3.n;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.q1;
import ph5.z;
import tw4.a;
import wq4.k72;
import wq4.lh4;

@a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/free/MusicMvFreeMakerPreviewUI;", "Lcom/tencent/mm/plugin/mv/ui/BaseMusicMvUI;", "<init>", "()V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MusicMvFreeMakerPreviewUI extends BaseMusicMvUI {

    /* renamed from: f, reason: collision with root package name */
    public final lh4 f142079f = new lh4();

    /* renamed from: g, reason: collision with root package name */
    public boolean f142080g;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c4w;
    }

    @Override // com.tencent.mm.plugin.mv.ui.BaseMusicMvUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, z.y0(new Class[]{h6.class, n.class, k6.class, x6.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 7 && i17 == -1) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z16;
        n nVar = (n) d05.z.f207384a.a(this).a(n.class);
        if (nVar.f220121m || nVar.f220122n || nVar.f220124p) {
            z16 = true;
            break;
        }
        LinkedList linkedList = nVar.f220119h;
        if (linkedList == null) {
            o.o("trackList");
            throw null;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (((k72) it.next()).getString(10) != null) {
                z16 = true;
                break;
            }
        }
        z16 = false;
        if (!z16) {
            nVar.getActivity().finish();
            return;
        }
        i1 i1Var = new i1((Context) nVar.getActivity(), 1, true);
        i1Var.s(true);
        i1Var.q(nVar.getResources().getString(R.string.h5_), 17, nVar.getResources().getDimensionPixelSize(R.dimen.f36742ja));
        i1Var.l(nVar.getContext().getResources().getColor(R.color.f35359a0));
        i1Var.f198461i = new k(nVar);
        i1Var.f198469q = new l(nVar, i1Var);
        i1Var.u();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x012c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0132 A[LOOP:1: B:36:0x00ee->B:54:0x0132, LOOP_END] */
    @Override // com.tencent.mm.plugin.mv.ui.BaseMusicMvUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 877
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.free.MusicMvFreeMakerPreviewUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        z0.a(z0.f209553a, false, 1, null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f142080g) {
            return;
        }
        this.f142080g = false;
    }
}
