package hj3;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.mmdata.rpt.VideoBGMSearchStruct;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.ListIterator;
import wq4.gg;
import wq4.v64;

/* loaded from: classes12.dex */
public final class j implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ EditorAudioSearchView f262199a;

    /* renamed from: b */
    public final /* synthetic */ boolean f262200b;

    public j(EditorAudioSearchView editorAudioSearchView, boolean z16) {
        this.f262199a = editorAudioSearchView;
        this.f262200b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Object objPrevious;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        EditorAudioSearchView editorAudioSearchView = this.f262199a;
        m2.j(editorAudioSearchView.f146705d, "LogStory: SearchdMusic callback " + i16 + ' ' + i17 + ", " + str, null);
        if (i16 == 0 && i17 == 0) {
            gg ggVar = (gg) fVar.f66523d;
            editorAudioSearchView.f146720v = ggVar.f399869d;
            editorAudioSearchView.f146721w++;
            LinkedList linkedList = ggVar.f399870e;
            kotlin.jvm.internal.o.d(linkedList);
            ArrayList arrayList = new ArrayList();
            int i18 = 0;
            for (Object obj2 : linkedList) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                AudioCacheInfo audioCacheInfoC = AudioCacheInfo.f146494J.c((v64) obj2, 3);
                audioCacheInfoC.f146504p = 4;
                audioCacheInfoC.f146511w = 0;
                audioCacheInfoC.f146512x = editorAudioSearchView.mRelatedRecId;
                arrayList.add(audioCacheInfoC);
                i18 = i19;
            }
            if (linkedList.size() == 10) {
                AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
                audioCacheInfo.f146503o = 5;
                arrayList.add(audioCacheInfo);
            }
            if (linkedList.isEmpty() && editorAudioSearchView.f146721w == 1) {
                LinearLayout linearLayout = editorAudioSearchView.f146716r;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                RecyclerView recyclerView = editorAudioSearchView.f146714p;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
                TextView textView = editorAudioSearchView.f146715q;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            } else {
                LinearLayout linearLayout2 = editorAudioSearchView.f146716r;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                RecyclerView recyclerView2 = editorAudioSearchView.f146714p;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
                TextView textView2 = editorAudioSearchView.f146715q;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                if (this.f262200b) {
                    dj3.m mVar = editorAudioSearchView.f146719u;
                    if (mVar != null) {
                        ArrayList arrayList2 = mVar.f211958d;
                        int size = arrayList2.size();
                        ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                objPrevious = null;
                                break;
                            }
                            objPrevious = listIterator.previous();
                            int i26 = ((AudioCacheInfo) objPrevious).f146503o;
                            if (i26 == 4 || i26 == 5 || i26 == 2) {
                                break;
                            }
                        }
                        AudioCacheInfo audioCacheInfo2 = (AudioCacheInfo) objPrevious;
                        if (audioCacheInfo2 != null) {
                            arrayList2.remove(audioCacheInfo2);
                        }
                        int size2 = arrayList2.size();
                        if (size == size2) {
                            arrayList2.addAll(arrayList);
                            mVar.notifyItemRangeInserted(size, arrayList.size());
                        } else {
                            arrayList2.addAll(arrayList);
                            mVar.notifyItemChanged(size2);
                            mVar.notifyItemRangeInserted(size, arrayList.size() - 1);
                        }
                    }
                } else {
                    dj3.m mVar2 = editorAudioSearchView.f146719u;
                    if (mVar2 != null) {
                        mVar2.y(arrayList);
                    }
                }
            }
            VideoBGMSearchStruct videoBGMSearchStruct = ii3.v.f270416j;
            videoBGMSearchStruct.f58635h = editorAudioSearchView.f146720v;
            videoBGMSearchStruct.f58631d = videoBGMSearchStruct.b("QueryContent", editorAudioSearchView.f146723y, true);
            m2.j(editorAudioSearchView.f146705d, "get audio list " + ggVar, null);
        } else if (editorAudioSearchView.f146721w == 0) {
            LinearLayout linearLayout3 = editorAudioSearchView.f146716r;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            RecyclerView recyclerView3 = editorAudioSearchView.f146714p;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
            TextView textView3 = editorAudioSearchView.f146715q;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        return null;
    }
}
