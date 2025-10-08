package mg3;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.finder.service.a1;
import com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioWithAlbumFragment;
import j42.z;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.d0;
import ph5.p0;
import pp2.x4;
import wq4.ss0;
import wq4.ts0;

/* loaded from: classes13.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabAudioWithAlbumFragment f304917d;

    public r(BizProfileTabAudioWithAlbumFragment bizProfileTabAudioWithAlbumFragment) {
        this.f304917d = bizProfileTabAudioWithAlbumFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioWithAlbumFragment$initTitle$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BizProfileTabAudioWithAlbumFragment.f145342m;
        BizProfileTabAudioWithAlbumFragment bizProfileTabAudioWithAlbumFragment = this.f304917d;
        bizProfileTabAudioWithAlbumFragment.getClass();
        Intent intent = new Intent();
        intent.putExtra("finder_username", bizProfileTabAudioWithAlbumFragment.f145336d);
        intent.putExtra("key_biz_username", bizProfileTabAudioWithAlbumFragment.f145337e);
        ts0 ts0Var = bizProfileTabAudioWithAlbumFragment.N().f261482g;
        intent.putExtra("key_audio_collection_count", ts0Var != null ? Integer.valueOf(ts0Var.getInteger(1)) : null);
        intent.putExtra("key_audio_category_type", bizProfileTabAudioWithAlbumFragment.N().f261479d);
        x4 x4Var = (x4) n0.c(x4.class);
        ts0 ts0Var2 = bizProfileTabAudioWithAlbumFragment.N().f261482g;
        Iterable list = ts0Var2 != null ? ts0Var2.getList(0) : null;
        if (list == null) {
            list = p0.f327427d;
        }
        ts0 ts0Var3 = bizProfileTabAudioWithAlbumFragment.N().f261482g;
        com.tencent.mm.protobuf.g byteString = ts0Var3 != null ? ts0Var3.getByteString(2) : null;
        ((a1) x4Var).getClass();
        ArrayList arrayList2 = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(new nj2.b((ss0) it.next()));
        }
        z.b(intent, 0, arrayList2, byteString, null);
        oq4.l.p(bizProfileTabAudioWithAlbumFragment, Scopes.PROFILE, "com.tencent.mm.plugin.finder.feed.ui.FinderTingAudioCollectionUI", intent, bizProfileTabAudioWithAlbumFragment.hashCode());
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioWithAlbumFragment$initTitle$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
