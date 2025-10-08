package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.CommandFunctionModelClass;
import com.tencent.map.lib.models.CommonParamsModelClass;
import com.tencent.map.lib.models.ReturnInfoModelClass;
import com.tencent.mapsdk.internal.tk.AnonymousClass97;
import com.tencent.mapsdk.internal.tk.AnonymousClass98;
import com.tencent.tencentmap.mapsdk.maps.VisualSettings;
import com.tencent.tencentmap.mapsdk.maps.model.LightColor;
import com.tencent.tencentmap.mapsdk.maps.model.LightDirection;
import com.tencent.tencentmap.mapsdk.maps.model.LightType;

/* loaded from: classes11.dex */
public final class z implements VisualSettings {

    /* renamed from: a, reason: collision with root package name */
    protected ne f33893a;

    /* renamed from: b, reason: collision with root package name */
    private tk f33894b;

    /* renamed from: e, reason: collision with root package name */
    private LightType f33897e;

    /* renamed from: c, reason: collision with root package name */
    private LightColor f33895c = new LightColor(1.0f, 1.0f, 1.0f);

    /* renamed from: d, reason: collision with root package name */
    private float f33896d = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    private LightDirection f33898f = new LightDirection(1.0f, 0.0f, 0.0f);

    /* renamed from: g, reason: collision with root package name */
    private LightColor f33899g = new LightColor(1.0f, 1.0f, 1.0f);

    /* renamed from: h, reason: collision with root package name */
    private float f33900h = 2.5f;

    public z(bd bdVar) {
        this.f33894b = bdVar.i();
        this.f33893a = (ne) bdVar;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.VisualSettings
    public final ReturnInfoModelClass.ReturnStatus executeVisualLayerSettings(CommandFunctionModelClass.BaseCommandFunction baseCommandFunction) {
        if (baseCommandFunction == null) {
            return new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.jsonparse);
        }
        String name = baseCommandFunction.getClass().getName();
        if (name.equals("com.tencent.map.lib.models.CommandFunctionModelClass$ErrorCommandFunction")) {
            return new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.unsupported);
        }
        if (!name.equals("com.tencent.map.lib.models.CommandFunctionModelClass$SetSpotOrDirectionalLightCommand")) {
            if (!name.equals("com.tencent.map.lib.models.CommandFunctionModelClass$SetAmbientLightCommand")) {
                return new ReturnInfoModelClass.ReturnStatus();
            }
            CommandFunctionModelClass.SetAmbientLightCommand setAmbientLightCommand = (CommandFunctionModelClass.SetAmbientLightCommand) baseCommandFunction;
            CommonParamsModelClass.MonoColorParams monoColorParams = setAmbientLightCommand.params.color;
            if (monoColorParams != null) {
                this.f33895c = new LightColor(monoColorParams.f30111r, monoColorParams.f30110g, monoColorParams.f30109b);
            }
            float f16 = setAmbientLightCommand.params.intensity;
            this.f33896d = f16;
            setAmbientLight(this.f33895c, f16);
            return new ReturnInfoModelClass.ReturnStatus();
        }
        CommandFunctionModelClass.SetSpotOrDirectionalLightCommand setSpotOrDirectionalLightCommand = (CommandFunctionModelClass.SetSpotOrDirectionalLightCommand) baseCommandFunction;
        CommonParamsModelClass.SpotOrDirectionalLightParams spotOrDirectionalLightParams = setSpotOrDirectionalLightCommand.params;
        int i16 = spotOrDirectionalLightParams.type;
        if (i16 == 0) {
            this.f33897e = LightType.SPOTLIGHT;
        } else {
            if (i16 != 1) {
                return new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.invalidparam.bindErrorMsg("type value must be 0 or 1"));
            }
            this.f33897e = LightType.DIRECTIONALLIGHT;
        }
        CommonParamsModelClass.MonoColorParams monoColorParams2 = spotOrDirectionalLightParams.color;
        if (monoColorParams2 != null) {
            this.f33899g = new LightColor(monoColorParams2.f30111r, monoColorParams2.f30110g, monoColorParams2.f30109b);
        }
        CommonParamsModelClass.DirectionalParams directionalParams = setSpotOrDirectionalLightCommand.params.direction;
        if (directionalParams != null) {
            this.f33898f = new LightDirection(directionalParams.f30106x, directionalParams.f30107y, directionalParams.f30108z);
        }
        float f17 = setSpotOrDirectionalLightCommand.params.intensity;
        this.f33900h = f17;
        setSpotOrDirectionalLight(this.f33897e, this.f33899g, this.f33898f, f17);
        return new ReturnInfoModelClass.ReturnStatus();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.VisualSettings
    public final void setAmbientLight(LightColor lightColor, float f16) {
        tk tkVar = this.f33894b;
        tkVar.a(tkVar.new AnonymousClass97(lightColor, f16));
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.VisualSettings
    public final void setSpotOrDirectionalLight(LightType lightType, LightColor lightColor, LightDirection lightDirection, float f16) {
        tk tkVar = this.f33894b;
        tkVar.a(tkVar.new AnonymousClass98(lightType, lightColor, lightDirection, f16));
    }
}
