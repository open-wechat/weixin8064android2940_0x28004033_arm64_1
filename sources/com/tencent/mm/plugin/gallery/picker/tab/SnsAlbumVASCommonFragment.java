package com.tencent.mm.plugin.gallery.picker.tab;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASCommonFragment;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/gallery/picker/tab/SnsAlbumVASCommonFragment;", "Lcom/tencent/mm/ui/vas/VASCommonFragment;", "<init>", "()V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SnsAlbumVASCommonFragment extends VASCommonFragment {
    @Override // com.tencent.mm.ui.vas.VASCommonFragment, com.tencent.mm.ui.vas.fragment.VASBaseFragment
    /* renamed from: O */
    public String getF197751d() {
        return "MicroMsg.SnsAlbumRecord.SnsPlaceHolderVASCommonFragment";
    }

    @Override // com.tencent.mm.ui.vas.VASCommonFragment, com.tencent.mm.ui.vas.fragment.VASBaseFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.tencent.mm.ui.vas.fragment.VASBaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        m2.j("MicroMsg.SnsAlbumRecord.SnsPlaceHolderVASCommonFragment", "onStart: ", null);
        super.onStart();
    }
}
