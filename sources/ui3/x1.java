package ui3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.StoryDoPublishStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;
import com.tencent.mm.vfs.w6;
import java.util.Objects;
import ki3.p3;
import ki3.r3;

/* loaded from: classes13.dex */
public final /* synthetic */ class x1 extends kotlin.jvm.internal.m implements di5.l {
    public x1(Object obj) {
        super(1, obj, RecordPluginLayout.class, "onStopRecord", "onStopRecord(Lcom/tencent/mm/media/widget/camerarecordview/data/MediaCaptureInfo;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String filePath;
        fn0.b p06 = (fn0.b) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        RecordPluginLayout recordPluginLayout = (RecordPluginLayout) this.receiver;
        int i16 = RecordPluginLayout.f146615x;
        recordPluginLayout.getClass();
        Objects.toString(p06);
        yi3.h hVar = yi3.h.f437076a;
        dn0.j jVar = recordPluginLayout.recordController;
        boolean z16 = false;
        hVar.n("KEY_MEDIA_SOURCE_INT", Integer.valueOf(jVar != null && jVar.f215047f ? 2 : 1));
        int i17 = p06.f231927e - p06.f231926d;
        RecordConfigProvider recordConfigProvider = recordPluginLayout.configProvider;
        int i18 = recordConfigProvider != null ? recordConfigProvider.f146472x : 0;
        if (recordConfigProvider != null && recordConfigProvider.F == 14) {
            dn0.j jVar2 = recordPluginLayout.recordController;
            if (jVar2 != null) {
                kn0.b bVar = jVar2.f215044c;
                filePath = bVar != null ? bVar.getFilePath() : null;
                if (filePath == null) {
                    filePath = "";
                }
            } else {
                filePath = null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordPluginLayout", "music scene stop duration not enough, videoPath:" + filePath + ", fileExist:" + w6.k(filePath), null);
            kk3.c0.f290904a.r(filePath);
            if (i17 >= i18 || i18 <= 0) {
                uh3.y yVar = recordPluginLayout.f146625t;
                if (yVar != null) {
                    ((vh3.h) yVar).e(2, p06);
                }
            } else {
                RecordConfigProvider recordConfigProvider2 = recordPluginLayout.configProvider;
                int i19 = recordConfigProvider2 != null ? recordConfigProvider2.f146472x : 1000;
                r3 r3Var = recordPluginLayout.recordPlugin;
                Context context = r3Var.f290225f.getContext();
                tw4.e1.x(context, context.getString(R.string.hu8, Integer.valueOf((int) (i19 / 1000.0f))), "", context.getString(R.string.f48584hu3), p3.f290194d);
                dn0.j jVar3 = recordPluginLayout.recordController;
                if (jVar3 != null) {
                    jVar3.e();
                }
                r3Var.reset();
            }
        } else {
            uh3.y yVar2 = recordPluginLayout.f146625t;
            if (yVar2 != null) {
                ((vh3.h) yVar2).e(2, p06);
            }
        }
        um0.p pVar = um0.p.f374274a;
        String str = p06.f231923a;
        RecordConfigProvider recordConfigProvider3 = recordPluginLayout.configProvider;
        pVar.a(str, recordConfigProvider3 != null ? recordConfigProvider3.f146458g : 1, recordConfigProvider3 != null ? recordConfigProvider3.f146457f : -1);
        String str2 = p06.f231923a;
        RecordConfigProvider recordConfigProvider4 = recordPluginLayout.configProvider;
        v63.x.g(str2, recordConfigProvider4 != null ? recordConfigProvider4.f146458g : 1, recordConfigProvider4 != null ? recordConfigProvider4.F : -1);
        StoryDoPublishStruct storyDoPublishStruct = yi3.h.f437079d;
        storyDoPublishStruct.f57954j = p06.f231927e - p06.f231926d;
        dn0.j jVar4 = recordPluginLayout.recordController;
        if (jVar4 != null && jVar4.f215047f) {
            z16 = true;
        }
        storyDoPublishStruct.f57955k = z16 ? 2L : 1L;
        yi3.j.f437087a.e(jVar4 != null ? jVar4.f215062u : null);
        return oh5.f0.f319900a;
    }
}
