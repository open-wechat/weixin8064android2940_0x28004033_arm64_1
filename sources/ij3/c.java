package ij3;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioFinderTabFragment;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedList;
import ph5.n0;
import tw4.u7;

/* loaded from: classes9.dex */
public final class c implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioFinderTabFragment f270505d;

    public c(EditorAudioFinderTabFragment editorAudioFinderTabFragment) {
        this.f270505d = editorAudioFinderTabFragment;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        EditorAudioFinderTabFragment editorAudioFinderTabFragment = this.f270505d;
        b bVar = (b) n0.Y(editorAudioFinderTabFragment.f146856d, i16);
        if (bVar != null) {
            boolean z16 = bVar.f270504f;
            boolean z17 = false;
            FinderObject finderObject = bVar.f270502d;
            if (z16) {
                FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                if (objectDesc != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) n0.X(media)) != null && finderMedia.getMediaType() == 2) {
                    z17 = true;
                }
                if (z17) {
                    u7.m(editorAudioFinderTabFragment.getContext(), is4.a.r(editorAudioFinderTabFragment.getContext(), R.string.jm2));
                    return;
                } else {
                    u7.m(editorAudioFinderTabFragment.getContext(), is4.a.r(editorAudioFinderTabFragment.getContext(), R.string.jm3));
                    return;
                }
            }
            if (bVar.f270503e) {
                return;
            }
            b bVar2 = (b) n0.Y(editorAudioFinderTabFragment.f146856d, editorAudioFinderTabFragment.f146857e);
            if (bVar2 != null) {
                bVar2.f270503e = false;
            }
            bVar.f270503e = true;
            adapter.notifyItemChanged(editorAudioFinderTabFragment.f146857e, 1);
            adapter.notifyItemChanged(i16, 1);
            editorAudioFinderTabFragment.f146857e = i16;
            di5.q onFinderVideoSelectListener = editorAudioFinderTabFragment.getOnFinderVideoSelectListener();
            if (onFinderVideoSelectListener != null) {
                onFinderVideoSelectListener.invoke(editorAudioFinderTabFragment, Integer.valueOf(i16), finderObject);
            }
        }
    }
}
