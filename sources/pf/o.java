package pf;

import com.google.protobuf.b4;
import com.google.protobuf.g4;
import com.google.protobuf.k8;
import com.google.protobuf.o8;
import com.google.protobuf.r3;
import com.google.protobuf.r8;
import com.google.protobuf.wa;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public interface o extends r8 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.r8
    /* synthetic */ Map getAllFields();

    e getAssets(int i16);

    int getAssetsCount();

    List<e> getAssetsList();

    f getAssetsOrBuilder(int i16);

    List<? extends f> getAssetsOrBuilderList();

    @Override // com.google.protobuf.r8
    /* synthetic */ k8 getDefaultInstanceForType();

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    /* synthetic */ o8 getDefaultInstanceForType();

    @Override // com.google.protobuf.r8
    /* synthetic */ r3 getDescriptorForType();

    long getExportDurationMs();

    String getExportMusicId();

    com.google.protobuf.y getExportMusicIdBytes();

    String getExportMusicSongName();

    com.google.protobuf.y getExportMusicSongNameBytes();

    p getExportMusicSourceType();

    String getExportTemplateId();

    com.google.protobuf.y getExportTemplateIdBytes();

    c0 getExportTemplateSourceType();

    @Override // com.google.protobuf.r8
    /* synthetic */ Object getField(b4 b4Var);

    String getFixedTemplateIds(int i16);

    com.google.protobuf.y getFixedTemplateIdsBytes(int i16);

    int getFixedTemplateIdsCount();

    List<String> getFixedTemplateIdsList();

    /* synthetic */ String getInitializationErrorString();

    /* synthetic */ b4 getOneofFieldDescriptor(g4 g4Var);

    /* synthetic */ Object getRepeatedField(b4 b4Var, int i16);

    /* synthetic */ int getRepeatedFieldCount(b4 b4Var);

    w getTemplateActions(int i16);

    int getTemplateActionsCount();

    List<w> getTemplateActionsList();

    x getTemplateActionsOrBuilder(int i16);

    List<? extends x> getTemplateActionsOrBuilderList();

    a0 getTemplateRecommendation();

    b0 getTemplateRecommendationOrBuilder();

    long getTotalPreviewDurationMs();

    @Override // com.google.protobuf.r8
    /* synthetic */ wa getUnknownFields();

    boolean hasExportDurationMs();

    boolean hasExportMusicId();

    boolean hasExportMusicSongName();

    boolean hasExportMusicSourceType();

    boolean hasExportTemplateId();

    boolean hasExportTemplateSourceType();

    @Override // com.google.protobuf.r8
    /* synthetic */ boolean hasField(b4 b4Var);

    /* synthetic */ boolean hasOneof(g4 g4Var);

    boolean hasTemplateRecommendation();

    boolean hasTotalPreviewDurationMs();

    @Override // com.google.protobuf.p8
    /* synthetic */ boolean isInitialized();
}
