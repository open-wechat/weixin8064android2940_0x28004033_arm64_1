package iy3;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.z1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.w6;
import java.util.ArrayList;
import java.util.List;
import wq4.q84;

/* loaded from: classes4.dex */
public class p extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f275144d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public l f275145e = null;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        int size = ((ArrayList) this.f275144d).size();
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        n nVar = (n) h3Var;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter$SnsAlbumItemViewHolder");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        p pVar = nVar.f275141f;
        List list = pVar.f275144d;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        q84 q84Var = ((e) ((ArrayList) list).get(i16)).f275108b;
        int i17 = q84Var.f408100e;
        i1 i1VarNa = l4.Na();
        View view = nVar.f275139d;
        i1VarNa.f0(q84Var, view, view.getContext().hashCode(), z1.IMG_SCENE_SNSUSER, w6.a());
        o oVar = new o(pVar);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        List list2 = pVar.f275144d;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        oVar.f275142a = ((e) ((ArrayList) list2).get(i16)).f275107a;
        oVar.f275143b = q84Var.f408099d;
        view.setTag(oVar);
        nVar.f275140e.setVisibility(q84Var.f408100e == 6 ? 0 : 8);
        SnsMethodCalculate.markEndTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter$SnsAlbumItemViewHolder");
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        n nVar = new n(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cqm, viewGroup, false));
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
        return nVar;
    }
}
